package com.learning2.accounts_jwt.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Get Response Data", description = "Response Wrapper for my APIs")
public class CombinedDTO {

    @Schema(description = "Account Details for Customer")
    private AccountsResponseDTO accountDetails;
    @Schema(description = "Customer Details")
    private CustomerResponseDTO customerDetails;
}
