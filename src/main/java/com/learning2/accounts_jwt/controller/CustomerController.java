package com.learning2.accounts_jwt.controller;

import com.learning2.accounts_jwt.dtos.*;
import com.learning2.accounts_jwt.services.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Customer Controller",
        description = "CRUD Operations pertaining to customers and their bank details")
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1/customers", produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
public class CustomerController {
    private final IAccountService accountService;

    //post

    @Operation(
            summary = "Create a new customer account",
            description = "Creates a new customer account and returns the newly created account details"
    )
    @PostMapping("/create")
    @ApiResponse(
            responseCode = "201",
            description = "Customer created successfully",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ResponseDTO.class)
            )
    )
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseDTO<CustomerResponseDTO>> createAccount(@Valid @RequestBody CustomersDTORequest customersDTORequest){
        ResponseDTO<CustomerResponseDTO> newCustomer = accountService.createAccount(customersDTORequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCustomer);
    }

    //get
    @GetMapping("/fetch")
    @Operation(
            summary = "Fetch customer details",
            description = "Returns customer details for a given phone number")
    @ApiResponse(
            responseCode = "200",
            description = "Fetch customer successful",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = CombinedDTO.class)
            )
    )
    public ResponseEntity<ResponseDTO<CombinedDTO>> getCustomer(@RequestParam @Pattern(regexp = "^[0-9]{10}$", message = "phone number should be 10 digits") String phoneNumber){
        ResponseDTO<CombinedDTO> customer = accountService.getAccount(phoneNumber);
        return ResponseEntity.ok(customer);
    }
    //get for http interface interservice communication
    @GetMapping("/{phoneNumber}")
    @Operation(
            summary = "Fetch customer details",
            description = "Returns customer details for a given phone number")
    @ApiResponse(
            responseCode = "200",
            description = "Fetch customer successful"
    )
    public ResponseEntity<?> getCustomerById(@PathVariable String phoneNumber){
        return ResponseEntity.ok(accountService.getAccount(phoneNumber));
    }
    //put
    @PutMapping("/update/{accountNumber}")
    @Operation(
            summary = "Update customer details",
            description = "Updates customer details for a given account number")
    @ApiResponse(
            responseCode = "200",
            description = "update customer successful",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = String.class)
            )
    )
    public ResponseEntity<String> updateCustomer(@PathVariable Long accountNumber, @Valid @RequestBody UpdateCustomerDataDTO updateCustomerDataDTO){
        boolean isUpdated = accountService.isUpdatingAccount(accountNumber, updateCustomerDataDTO);
        if(isUpdated){
            return ResponseEntity.ok("Customer updated Successfully");
        }else{
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    //delete
    @Operation(
            summary = "Delete customer details",
            description = "Delete customer details for a given account number")
    @ApiResponse(
            responseCode = "200",
            description = "Delete customer successful",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = String.class)
            )
    )
    @DeleteMapping("/delete/{accountNumber}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long accountNumber){
        boolean isDeleted = accountService.deleteAccount(accountNumber);
        if(isDeleted){
            return ResponseEntity.ok("Customer deleted Successfully");
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    @PostMapping("/create-user")
    public ResponseEntity<String> createUser(@RequestBody CustomUserRequest customUserRequest){
        boolean created = accountService.createUser(customUserRequest);
        if(created){
            return ResponseEntity.ok("User Created Successfully");
        }else{
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login (@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(accountService.login(loginRequest));
    }

}

