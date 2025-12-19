package com.example.jobbridge.Entity.IA;

import lombok.Data;

@Data
public class ResumeResponse {

    private String message ;

    public ResumeResponse(String message) {
        this.message = message;
    }
}
