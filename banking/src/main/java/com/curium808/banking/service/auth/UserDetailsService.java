/*
package com.curium808.banking.service.auth;

import com.curium808.banking.models.User;
import com.curium808.banking.repositories.UsersRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    private UsersRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user =  repository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("No user was found with the provider email "));
        // Retourne un UserDetails basé sur l'utilisateur récupéré
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                user.getAuthorities() // Assure-toi que cette méthode retourne les rôles ou les permissions
        );
    }
}
*/
