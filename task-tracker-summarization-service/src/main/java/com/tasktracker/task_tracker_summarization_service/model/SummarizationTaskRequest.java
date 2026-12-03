package com.tasktracker.task_tracker_summarization_service.model;

import java.time.LocalDateTime;
import java.util.List;

public record SummarizationTaskRequest(
        String requestId,
        LocalDateTime from,
        LocalDateTime to,
        List<TaskBrief> completed,
        List<TaskBrief> open
) {
}
