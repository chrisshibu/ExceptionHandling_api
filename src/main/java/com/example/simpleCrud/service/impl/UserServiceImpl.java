package com.example.simpleCrud.service.impl;

import com.example.simpleCrud.dto.AccountDto.AccountResponse;
import com.example.simpleCrud.dto.UserDto.UserRequest;
import com.example.simpleCrud.dto.UserDto.UserResponse;
import com.example.simpleCrud.entity.User;
import com.example.simpleCrud.exception.ResourceNotFoundException;
import com.example.simpleCrud.repository.UserRepository;
import com.example.simpleCrud.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse createUser(UserRequest request){
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();

        User saved = userRepository.save(user);
        return mapToResponse(saved);
    }

    @Override
    public UserResponse getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User not found with id "+id));

        return mapToResponse(user);
    }

    @Override
    public List<UserResponse>  getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User not found with id " +id));
        userRepository.delete(user);
    }

    private UserResponse mapToResponse(User user){
        List<AccountResponse> accountResponses = user.getAccounts()== null
                ? List.of()
                : user.getAccounts().stream()
                    .map(acc->new AccountResponse(
                            acc.getId(),
                            acc.getType(),
                            acc.getBalance(),
                            user.getId()))
                .collect(Collectors.toList());

        return new UserResponse(user.getId(), user.getName(), user.getEmail(), accountResponses);
    }


}
