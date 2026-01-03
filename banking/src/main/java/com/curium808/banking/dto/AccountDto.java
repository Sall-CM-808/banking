package com.curium808.banking.dto;

import com.curium808.banking.models.Account;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class AccountDto {
    private Integer id;

    private String iban;

    private UserDto user;

    public static AccountDto fromEntity(Account account) {
        return AccountDto.builder()
                .iban(account.getIban())
                .id(account.getId())
                .user(UserDto.fromEntity(account.getUser()))
                .build();
    }

    public static Account toEntity(AccountDto account) {
        return Account.builder()
                .iban(account.getIban())
                .id(account.getId())
                .user(UserDto.toEntity(account.getUser()))
                .build();
    }
}
