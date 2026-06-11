package com.example.simpleCrud.service.impl;

import com.example.simpleCrud.dto.AccountDto.AccountRequest;
import com.example.simpleCrud.dto.AccountDto.AccountResponse;
import com.example.simpleCrud.entity.Account;
import com.example.simpleCrud.entity.User;
import com.example.simpleCrud.exception.ResourceNotFoundException;
import com.example.simpleCrud.repository.AccountRepository;
import com.example.simpleCrud.repository.UserRepository;
import com.example.simpleCrud.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepo;
    private final UserRepository userRepository;

    @Override
    public AccountResponse createAccount(AccountRequest request){
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(()->new ResourceNotFoundException("User not found with id:" + request.getUserId()));

        Account account = Account.builder()
                .type(request.getType())
                .balance(request.getBalance())
                .user(user)
                .build();

        Account saved = accountRepo.save(account);

        return mapToResponse(saved);
    }

    @Override
    public AccountResponse getAccountById(Long id){
        Account account = accountRepo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Account not found with id:" + id));
        return mapToResponse(account);
    }

    @Override
    public List<AccountResponse> getAllAccounts(){
        return accountRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long id){
        Account account = accountRepo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Account not found with id:"+id));
        accountRepo.delete(account);
    }

    private AccountResponse mapToResponse(Account account){
        return new AccountResponse(
                account.getId(),
                account.getType(),
                account.getBalance(),
                account.getUser().getId()
        );
    }

}
