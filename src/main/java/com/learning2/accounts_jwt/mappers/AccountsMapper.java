package com.learning2.accounts_jwt.mappers;

import com.learning2.accounts_jwt.dtos.AccountsDTORequest;
import com.learning2.accounts_jwt.dtos.AccountsResponseDTO;
import com.learning2.accounts_jwt.model.Accounts;

public class AccountsMapper {

    public static AccountsResponseDTO mapToAccountsResponseDTO(AccountsResponseDTO accountsResponseDTO, Accounts accounts) {
        accountsResponseDTO.setCustomerId(accounts.getCustomerId());
        accountsResponseDTO.setAccountNumber(accounts.getAccountNumber());
        accountsResponseDTO.setAccountType(accounts.getAccountType());
        accountsResponseDTO.setBranchAddress(accounts.getBranchAddress());
        return accountsResponseDTO;
    }
    public static Accounts mapToAccounts(Accounts accounts, AccountsDTORequest accountsDTORequest) {


        accounts.setAccountType(accountsDTORequest.getAccountType());
        accounts.setAccountNumber(accounts.getAccountNumber());
        accounts.setBranchAddress(accountsDTORequest.getBranchAddress());
        return accounts;
    }
}
