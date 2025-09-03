package com.learning2.accounts_jwt.dtos;

import com.learning2.accounts_jwt.utils.AccountTypes;
import lombok.Data;

@Data
public class AccountsDTORequest {

    public AccountTypes accountType;
    public Long accountNumber;
    public String branchAddress;
}
