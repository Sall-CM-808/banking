package com.curium808.banking.service.impl;

//import com.curium808.banking.config.JwtUtils;
import com.curium808.banking.dto.AccountDto;
import com.curium808.banking.dto.AuthenticationRequest;
import com.curium808.banking.dto.AuthenticationResponse;
import com.curium808.banking.dto.UserDto;
import com.curium808.banking.models.Account;
import com.curium808.banking.models.Role;
import com.curium808.banking.models.User;
import com.curium808.banking.repositories.RoleRepository;
import com.curium808.banking.repositories.UsersRepository;
import com.curium808.banking.service.AccountService;
import com.curium808.banking.service.UserService;
import com.curium808.banking.validators.ObjectsValidator;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
/*import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;*/
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService {

    private final UsersRepository repository;
    private final ObjectsValidator<UserDto> validator;
    private final AccountService accountService;
    //private final PasswordEncoder passwordEncoder;
 //   private final JwtUtils jwtUtils;
    //private final AuthenticationManager authManager;
    private final RoleRepository roleRepository;

    @Override
    public Integer save(UserDto dto) {
        validator.validate(dto);
        User user = UserDto.toEntity(dto);
       // user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user).getId();
    }

    @Override
    public List<UserDto> findAll() {
        return repository.findAll()
                .stream()
                .map(UserDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto findById(Integer id) {
        return repository.findById(id)
                .map(UserDto::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException("no user was found with id: " + id));
    }

    @Override
    public void delete(Integer id) {

        //todo check before delete;
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public Integer validateAccount(Integer id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No user was found with id: " + id));

        // Vérification si un compte existe pour l'utilisateur
        Optional<Account> existingAccount = accountService.findByUserId(user.getId());

        if (existingAccount.isPresent()) {
            Account account = existingAccount.get();
            if (!account.isActive()) {
                account.setActive(true);
                accountService.save(AccountDto.fromEntity(account));
            }
        } else {
            AccountDto accountDto = AccountDto.builder()
                    .user(UserDto.fromEntity(user))
                    .build();
            accountService.save(accountDto);
        }

        user.setActive(true);
        repository.save(user);
        return user.getId();
    }


    @Override
    public Integer invalidateAccount(Integer id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("no user was found with id: " + id));

        user.setActive(false);
        repository.save(user);
        return user.getId();
    }
/*
    @Override
    public AuthenticationResponse register(UserDto userDto) {
        validator.validate(userDto);
        User user = UserDto.toEntity(userDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(findOrCreateRole("ROLE_USER"));
        var savedUser = repository.save(user);
        String token = jwtUtils.generateToken(savedUser);
        return AuthenticationResponse.builder().token(token).build();
    }

    @Override
    public AuthenticationResponse authentificate(AuthenticationRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        final UserDetails user = repository.findByEmail(request.getEmail()).get();
        final String token = jwtUtils.generateToken(user);
        return AuthenticationResponse.builder().token(token).build();
    }
    
    private Role findOrCreateRole(String roleName) {
        Role role = roleRepository.findByName(roleName)
                .orElse(null);
        if (role == null) {
            return roleRepository.save(Role.builder()
                    .name(roleName)
                    .build());
        }
        return role;
    }*/
}
