package com.learning2.accounts_jwt.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Customer Update Data", description = "Customer Details")
public class UpdateCustomerDataDTO {

    @NotEmpty(message = "Name is mandatory")
    @Size(min = 3, max = 20, message = "Name must be between 3 and 20 digits")
    @Schema(description = "Customer Name", example = "<NAME>")
    public String name;

    @NotEmpty(message = "Phone number is mandatory")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number should be 10 digits")
    @Schema(description = "Customer Phone Number", example = "<PhoneNumber>")
    public String phoneNumber;

    @NotEmpty(message = "Email is mandatory")
    @Email(message = "Email should be a valid value")
    @Schema(description = "Customer Email", example = "<EMAIL>")
    public String email;
}
