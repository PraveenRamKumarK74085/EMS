package com.example.employee.entity;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class Error {
    private String status;
    private String msg;
    private LocalDateTime timeStamp;

    public Error(String status, String msg, LocalDateTime timeStamp) {
        this.status = status;
        this.msg = msg;
        this.timeStamp = timeStamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
