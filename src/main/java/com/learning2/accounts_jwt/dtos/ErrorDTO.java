package com.learning2.accounts_jwt.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(name = "Error", description = "Error Details")
public class ErrorDTO {


    @Schema(description = "Error Code", example = "http://api/v1/customer")
    private String apiPath;

    @Schema(description = "Error Status Code", example = "404")
    private HttpStatus errorCode;

    @Schema(description = "Error Status Message", example = "Customer Not Found")
    private String statusMessage;

    @Schema(description = "Error Time", example = "2025-08-20T10:00:00")
    private LocalDateTime errorTime;

}
