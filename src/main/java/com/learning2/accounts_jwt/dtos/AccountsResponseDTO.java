package com.learning2.accounts_jwt.dtos;

import com.learning2.accounts_jwt.utils.AccountTypes;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Accounts Response Data", description = "Account Details")
public class AccountsResponseDTO {


    @Schema(description = "Account Type", example = "Current")
    private AccountTypes accountType;

    @Schema(description = "Customer Id", example = "1")
    private Long customerId;

    @Schema(description = "Account Number", example = "12345678911")
    private Long accountNumber;

    @Schema(description = "Branch Address", example = "123, ABC Street, New York")
    private String branchAddress;
}
