
package com.example.JavaChat.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponse {

    private int status;
    private List<String> messages;
    private LocalDateTime timestamp;

    public ErrorResponse(int status, List<String> messages) {
        this.status = status;
        this.messages = messages;
        this.timestamp = LocalDateTime.now();
    }

    public int getStatus() {
        return status;
    }

    public List<String> getMessages() {
        return messages;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
