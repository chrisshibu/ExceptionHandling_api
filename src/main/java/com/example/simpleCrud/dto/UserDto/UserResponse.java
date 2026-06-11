package com.example.simpleCrud.dto.UserDto;

import com.example.simpleCrud.dto.AccountDto.AccountResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private List<AccountResponse> accounts;
}
