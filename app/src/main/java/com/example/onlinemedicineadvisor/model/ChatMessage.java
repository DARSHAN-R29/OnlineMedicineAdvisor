package com.example.onlinemedicineadvisor.model;

public class ChatMessage {

    private String message;
    private boolean isUser;
    private String time;  // ⬅ NEW FIELD

    public ChatMessage() { }

    public ChatMessage(String message, boolean isUser, String time) {
        this.message = message;
        this.isUser = isUser;
        this.time = time;
    }

    public String getMessage() {
        return message;
    }

    public boolean isUser() {
        return isUser;
    }

    public String getTime() {
        return time;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setUser(boolean user) {
        isUser = user;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
