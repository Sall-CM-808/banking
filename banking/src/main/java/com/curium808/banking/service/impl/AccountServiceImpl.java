package com.curium808.banking.service.impl;

import com.curium808.banking.Exceptions.OperationNonPermittedException;
import com.curium808.banking.dto.AccountDto;
import com.curium808.banking.models.Account;
import com.curium808.banking.repositories.AccountRepository;
import com.curium808.banking.service.AccountService;
import com.curium808.banking.validators.ObjectsValidator;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.iban4j.CountryCode;
import org.iban4j.Iban;
import org.springframework.stereotype.Service;

import javax.security.auth.login.AccountNotFoundException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;
    private final ObjectsValidator<AccountDto> validator;

    @Override
    public Integer save(AccountDto dto) {
        validator.validate(dto);
        Account account = AccountDto.toEntity(dto);
        boolean userHasAlreadyAccount = repository.findByUserId(account.getUser().getId()).isPresent();
        if(userHasAlreadyAccount && account.getUser().isActive()) {
            throw new OperationNonPermittedException(
                    "the select user already has an account with id " + account.getUser().getId(),
                    "create account",
                    "account service",
                    "account creation"
            );
        }
        if(dto.getId() == null) {
            account.setIban(generateRandomIban());
        }
        return repository.save(account).getId();
    }

    @Override
    public List<AccountDto> findAll() {
        return repository.findAll()
                .stream()
                .map(AccountDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public AccountDto findById(Integer id) {
        return repository.findById(id)
                .map(AccountDto::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException("No account found with id: " + id));
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    private String generateRandomIban(){
        // todo generate Iban
        String iban = Iban.random(CountryCode.DE).toFormattedString();
        // check Iban exist
        boolean ibanExist = repository.findByIban(iban).isPresent();
        // if iban exist -> generate new iban
        if (ibanExist){
            generateRandomIban();
        }
        //if not exist ->
        return iban;
    }

    @Override
    public Optional<Account> findByUserId(Integer id) {
        return repository.findByUserId(id);
    }
}
