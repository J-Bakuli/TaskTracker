package com.tasktracker.task_tracker_summarization_service.model;

public record SummarizationTaskResponse(
        String requestId,
        String report,
        boolean success,
        String error) {
}
