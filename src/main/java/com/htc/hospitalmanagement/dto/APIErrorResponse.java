package com.htc.hospitalmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class APIErrorResponse {
    
    private String message;
    private String status;
    private Integer statusCode;
    private Long timestamp;
    private String path;
}
