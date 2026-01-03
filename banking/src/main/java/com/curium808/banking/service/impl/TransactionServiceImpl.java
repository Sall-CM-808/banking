package com.curium808.banking.service.impl;

import com.curium808.banking.dto.TransactionDto;
import com.curium808.banking.models.Transaction;
import com.curium808.banking.models.TransactionType;
import com.curium808.banking.models.User;
import com.curium808.banking.repositories.TransactionRepository;
import com.curium808.banking.repositories.UsersRepository;
import com.curium808.banking.service.TransactionService;
import com.curium808.banking.validators.ObjectsValidator;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository repository;
    private final ObjectsValidator<TransactionDto> validator;
    private final UsersRepository usersRepository;

    @Override
    public Integer save(TransactionDto dto) {
        // reperation de l'utilisateur dans la base avant de persister
        User user = usersRepository.findById(dto.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + dto.getUserId()));

        validator.validate(dto);
        Transaction transaction = TransactionDto.toEntity(dto, user);
        BigDecimal transactionMultiply = BigDecimal.valueOf(transactionType(transaction.getType()));
        BigDecimal amount = transaction.getAmount().multiply(transactionMultiply);
        transaction.setAmount(amount);
        return repository.save(transaction).getId();
    }

    @Override
    public List<TransactionDto> findAll() {
        return repository.findAll()
                .stream()
                .map(TransactionDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public TransactionDto findById(Integer id) {
        return repository.findById(id)
                .map(TransactionDto::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found"+id));
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    private int transactionType(TransactionType type){
        return TransactionType.TRANFERT == type ? -1 : 1;
    }

    @Override
    public List<TransactionDto> findAllByUserId(Integer userId) {
        return repository.findAllByUserId(userId)
                .stream()
                .map(TransactionDto::fromEntity)
                .collect(Collectors.toList());
    }

}
