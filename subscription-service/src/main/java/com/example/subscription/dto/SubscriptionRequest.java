package com.example.subscription.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class SubscriptionRequest {

    @NotBlank(message = "customerName obbligatorio")
    private String customerName;

    @NotBlank(message = "plan obbligatorio")
    private String plan;

    @NotNull(message = "monthlyPrice obbligatorio")
    @Min(value = 1, message = "monthlyPrice deve essere maggiore di zero")
    private Double monthlyPrice;
}