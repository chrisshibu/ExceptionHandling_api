package com.example.simpleCrud.dto.AccountDto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRequest {
    @NotBlank(message = "Account type is required")
    private String type;

    @NotNull(message = "Balance is required")
    private Double balance;

    @NotNull(message = "UserId is required")
    private Long userId;

}
