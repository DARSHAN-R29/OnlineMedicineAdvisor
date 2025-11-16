package com.example.onlinemedicineadvisor.model;

public class MessageModel {

    private String message;
    private boolean isSender;
    private String time;

    public MessageModel() {
        // empty constructor
    }

    public MessageModel(String message, boolean isSender, String time) {
        this.message = message;
        this.isSender = isSender;
        this.time = time;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSender() {
        return isSender;
    }

    public String getTime() {
        return time;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSender(boolean sender) {
        isSender = sender;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
