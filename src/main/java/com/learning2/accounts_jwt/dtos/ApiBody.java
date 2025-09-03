package com.learning2.accounts_jwt.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Schema(name = "Response Body", description = "Response Body for my APIs")
public class ApiBody<T> {

    @Schema(description = "Response Payload", example = "{name: 'Alex', email: '<EMAIL>'}")
    private T payload;

    @Schema(description = "Response Metadata", example = "{pages: 10")
    private Object metadata;
}
