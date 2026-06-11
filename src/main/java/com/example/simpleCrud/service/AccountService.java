package com.example.simpleCrud.service;

import com.example.simpleCrud.dto.AccountDto.AccountRequest;
import com.example.simpleCrud.dto.AccountDto.AccountResponse;
import java.util.List;

public interface AccountService {
    AccountResponse createAccount(AccountRequest request);
    AccountResponse getAccountById(Long id);
    List<AccountResponse> getAllAccounts();
    void deleteAccount(Long id);
}
