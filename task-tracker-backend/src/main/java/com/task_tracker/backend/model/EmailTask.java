package com.task_tracker.backend.model;

public record EmailTask(
        String recipient,
        String subject,
        String text) {
}
