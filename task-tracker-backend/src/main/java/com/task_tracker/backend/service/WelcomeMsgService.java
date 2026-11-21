package com.task_tracker.backend.service;

import com.task_tracker.backend.model.EmailTask;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@RequiredArgsConstructor
@Service
public class WelcomeMsgService {
    private static final String EMAIL_SENDING_TASKS = "EMAIL_SENDING_TASKS";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void sendWelcome(String email) {
        EmailTask emailTask = new EmailTask(
                email,
                "Hello newcomer!",
                "We wish you happy task tracking"
        );
        String payload = objectMapper.writeValueAsString(emailTask);
        kafkaTemplate.send(EMAIL_SENDING_TASKS, payload);
        log.info("Welcome email task published: recipient={}", email);
    }
}
