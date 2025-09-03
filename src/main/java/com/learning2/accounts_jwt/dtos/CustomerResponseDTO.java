package com.learning2.accounts_jwt.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Customer Response Data", description = "Customer Details")
public class CustomerResponseDTO {


    @Schema(description = "Customer Id", example = "1")
    private Long customerId;

    @Schema(description = "Customer Name", example = "<NAME>")
    private String name;

    @Schema(description = "Customer Email", example = "<EMAIL>")
    private String email;

    @Schema(description = "Customer Phone Number", example = "<PhoneNumber>")
    private String phoneNumber;

}
