package com.curium808.banking.service;

import com.curium808.banking.dto.AccountDto;
import com.curium808.banking.models.Account;

import java.util.Optional;

public interface AccountService extends AbstractService<AccountDto> {

    Optional<Account> findByUserId(Integer id);
}
