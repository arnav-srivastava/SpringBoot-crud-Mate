package com.crudmate.springboot.springboot_crudmate.dto;

import lombok.Builder;
import lombok.Data;


import java.time.Instant;


@Data
@Builder
public class ApiError {
    private String error;
    private String message;
    private int status;
    private Instant timestamp;


}