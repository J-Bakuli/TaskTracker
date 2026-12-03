package com.tasktracker.task_tracker_summarization_service.listener;

import com.tasktracker.task_tracker_summarization_service.model.SummarizationTaskRequest;
import com.tasktracker.task_tracker_summarization_service.model.SummarizationTaskResponse;
import com.tasktracker.task_tracker_summarization_service.service.SummarizationTaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class SummarizationTaskListener {
    static final String REQUEST_TOPIC = "SUMMARIZATION_TASKS";
    static final String REPLY_TOPIC = "SUMMARIZATION_RESULTS";

    private final SummarizationTaskService summarizationTaskService;
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @KafkaListener(topics = REQUEST_TOPIC, groupId = "summarization-service-group")
    public void handle(String payload) {
        log.info("Summarization request received: {}", payload);
        SummarizationTaskRequest request = readRequest(payload);
        if (request == null) {
            return;
        }
        try {
            String report = summarizationTaskService.summarize(request);
            send(new SummarizationTaskResponse(request.requestId(), report, true, null));
        } catch (RuntimeException e) {
            log.error("Failed to build report for requestId={}: {}", request.requestId(), e.getMessage(), e);
            send(new SummarizationTaskResponse(request.requestId(), null, false, e.getMessage()));
        }
    }
}