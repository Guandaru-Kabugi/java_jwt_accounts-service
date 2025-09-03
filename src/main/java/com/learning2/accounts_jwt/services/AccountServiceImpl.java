package com.learning2.accounts_jwt.services;


import com.learning2.accounts_jwt.dtos.*;
import com.learning2.accounts_jwt.errors.CustomerAlreadyExistsException;
import com.learning2.accounts_jwt.errors.ResourceNotFoundException;
import com.learning2.accounts_jwt.filters.JwtService;
import com.learning2.accounts_jwt.mappers.AccountsMapper;
import com.learning2.accounts_jwt.mappers.CustomUserMapper;
import com.learning2.accounts_jwt.mappers.CustomerMapper;
import com.learning2.accounts_jwt.model.*;
import com.learning2.accounts_jwt.repository.AccountsRepository;
import com.learning2.accounts_jwt.repository.CustomerRepository;
import com.learning2.accounts_jwt.repository.JwtUserRepository;
import com.learning2.accounts_jwt.utils.AccountTypes;
import com.learning2.accounts_jwt.utils.Constants;
import com.learning2.accounts_jwt.utils.ResponseType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountServiceImpl implements IAccountService{
    private final CustomerRepository customerRepository;
    private final AccountsRepository accountsRepository;
    private final CustomUserMapper customUserMapper;
    private final JwtUserRepository jwtUserRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    @Override
    public ResponseDTO<CustomerResponseDTO> createAccount(CustomersDTORequest customersDTORequest) {
        Customer customer = new Customer();
        CustomerMapper.mapToCustomer(customersDTORequest, customer);
        Optional<Customer> existingCustomer = customerRepository.findByPhoneNumber(customersDTORequest.getPhoneNumber());
        if(existingCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Customer Already Exists with this number" + customersDTORequest.getPhoneNumber());
        }
        Customer newCustomer = customerRepository.save(customer);
        accountsRepository.save(newAccount(newCustomer));
        CustomerResponseDTO customerResponseDTO = CustomerMapper.mapToCustomerResponseDTO(newCustomer, new CustomerResponseDTO());
        ApiBody<CustomerResponseDTO> dtoApiBody = new ApiBody<>();
        dtoApiBody.setPayload(customerResponseDTO);
        return new ResponseDTO<>(
                Collections.emptyMap(),
                dtoApiBody,
                "201 Success",
                "Customer created Successfully",
                ResponseType.SUCCESS
        );


    }


    private Accounts newAccount(Customer customer){
        Accounts account = new Accounts();
        account.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 10000000000L + new Random().nextInt(900000000);
        account.setAccountNumber(randomAccNumber);
        account.setBranchAddress(Constants.ADDRESS);
        account.setAccountType(AccountTypes.SAVING);
        return account;

    }
    @Override
    public ResponseDTO<CombinedDTO> getAccount(String phoneNumber) {
        Customer customer = customerRepository.findByPhoneNumber(phoneNumber).orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", phoneNumber));
        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(() -> new ResourceNotFoundException("Accounts", "CustomerId", customer.getCustomerId().toString()));
        CustomerResponseDTO customerResponseDTO = CustomerMapper.mapToCustomerResponseDTO(customer, new CustomerResponseDTO());
        AccountsResponseDTO accountsResponseDTO = AccountsMapper.mapToAccountsResponseDTO(new AccountsResponseDTO(), accounts);
        CombinedDTO combinedDTO = new CombinedDTO();
        combinedDTO.setAccountDetails(accountsResponseDTO);
        combinedDTO.setCustomerDetails(customerResponseDTO);

        ApiBody<CombinedDTO> dtoApiBody = new ApiBody<>();
        dtoApiBody.setPayload(combinedDTO);
        return new ResponseDTO<>(
                Collections.emptyMap(),
                dtoApiBody,
                "200 Success",
                "Customer fetched Successfully",
                ResponseType.SUCCESS
        );

    }

    @Override
    public boolean isUpdatingAccount(Long accountNumber, UpdateCustomerDataDTO updateCustomerDataDTO) {
        boolean isUpdating = false;
        Accounts accounts = accountsRepository.findById(accountNumber).orElseThrow(() -> new ResourceNotFoundException("Accounts", "AccountNumber", accountNumber.toString()));
        Customer customer = customerRepository.findById(accounts.getCustomerId()).orElseThrow(() -> new ResourceNotFoundException("Customer", "CustomerId", accounts.getCustomerId().toString()));
        CustomerMapper.mapUpdatedCustomer(updateCustomerDataDTO, customer);
        customerRepository.save(customer);
        return true;
    }

    @Override
    public boolean deleteAccount(Long accountNumber) {
        Accounts accounts = accountsRepository.findById(accountNumber).orElseThrow(() -> new ResourceNotFoundException("Accounts", "AccountNumber", accountNumber.toString()));
        long customerId = accounts.getCustomerId();
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer", "customerId", String.valueOf(customerId)));
        customerRepository.delete(customer);
        accountsRepository.delete(accounts);
        return true;

    }

    @Override
    public boolean getCustomer(String phoneNumber) {
        boolean customerExists = customerRepository.findByPhoneNumber(phoneNumber).isPresent();
        if(customerExists){
            return true;
        }else{
            throw new ResourceNotFoundException("Customer", "mobileNumber", phoneNumber);
        }
    }

    @Override
    public boolean createUser(CustomUserRequest customUserRequest) {
        User user = new User();
        Optional<User> existingUser = jwtUserRepository.findByEmail(customUserRequest.getEmail());
        if(existingUser.isPresent()){
            throw new CustomerAlreadyExistsException("User Already Exists with this email" + customUserRequest.getEmail());
        }
        customUserMapper.mapToCustomUser(customUserRequest, user);
        jwtUserRepository.save(user);
        return true;
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        try{
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            List<String> roles = userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();
            Map<String, Object> claims = new HashMap<>();
            claims.put("email", userDetails.getUsername());
            claims.put("roles", roles);
            claims.put("sub", userDetails.getUsername());
            String jwt = jwtService.generateToken(claims, userDetails);
            return new LoginResponse(jwt, userDetails.getUsername(), roles);
        }catch (Exception e){
            throw new ResourceNotFoundException("User", "email", loginRequest.getEmail());
        }
    }


}
