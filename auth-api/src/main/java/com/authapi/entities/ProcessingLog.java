package com.authapi.entities;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "processing_log")
@Getter
@Setter
public class ProcessingLog {
    @Id
    private UUID id = UUID.randomUUID();

    private UUID userId;
    private String inputText;
    private String outputText;
    private Date createdAt = new Date();

    public ProcessingLog(){}

    public ProcessingLog(UUID userId, String inputText, String outputText){
        this.userId = userId;
        this.inputText = inputText;
        this.outputText = outputText;
    }
}