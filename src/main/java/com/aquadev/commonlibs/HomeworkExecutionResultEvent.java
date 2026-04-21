package com.aquadev.commonlibs;

import java.time.Instant;
import java.util.UUID;

public record HomeworkExecutionResultEvent(
        UUID executionId,
        HomeworkExecutionStatus status,
        String resultS3Key,
        String resultFilename,
        String resultText,
        String errorMessage,
        Instant createdAt
) {
    public static HomeworkExecutionResultEvent completed(UUID executionId, String s3Key) {
        return completed(executionId, s3Key, null);
    }

    public static HomeworkExecutionResultEvent completed(UUID executionId, String s3Key, String resultFilename) {
        return new HomeworkExecutionResultEvent(
                executionId,
                HomeworkExecutionStatus.DONE,
                s3Key,
                resultFilename,
                null,
                null,
                Instant.now()
        );
    }

    public static HomeworkExecutionResultEvent completedText(UUID executionId, String text) {
        return new HomeworkExecutionResultEvent(
                executionId,
                HomeworkExecutionStatus.DONE,
                null,
                null,
                text,
                null,
                Instant.now()
        );
    }

    public static HomeworkExecutionResultEvent failed(UUID executionId, String errorMessage) {
        return new HomeworkExecutionResultEvent(
                executionId,
                HomeworkExecutionStatus.FAILED,
                null,
                null,
                null,
                errorMessage,
                Instant.now()
        );
    }
}
