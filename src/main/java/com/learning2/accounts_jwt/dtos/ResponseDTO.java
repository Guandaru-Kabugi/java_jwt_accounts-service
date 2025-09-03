package com.learning2.accounts_jwt.dtos;

import com.learning2.accounts_jwt.utils.ResponseType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(name = "Response",
        description = "Response Wrapper for my APIs")
public class ResponseDTO<T> {

    @Schema(description = "Response Headers", example = "{Content-Type=application/json}")
    private Object headers;

    @Schema(description = "Response Body")
    private ApiBody<T> body;

    @Schema(description = "Response StatusCode", example = "200")
    private String statusCode;

    @Schema(description = "Response StatusMessage", example = "User Created Successfully")
    private String statusMessage;

    @Schema(description = "Response Type", example = "Success")
    private ResponseType responseType;
}
