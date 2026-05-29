package com.example.audit.dto;

import javax.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class AuditRequest {

    @NotBlank(message = "action obbligatoria")
    private String action;

    @NotBlank(message = "username obbligatorio")
    private String username;
}