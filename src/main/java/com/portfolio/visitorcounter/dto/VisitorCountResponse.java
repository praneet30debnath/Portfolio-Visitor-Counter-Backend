package com.portfolio.visitorcounter.dto;

public class VisitorCountResponse {
    private Long count;
    private String message;

    public VisitorCountResponse() {
    }

    public VisitorCountResponse(Long count, String message) {
        this.count = count;
        this.message = message;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
