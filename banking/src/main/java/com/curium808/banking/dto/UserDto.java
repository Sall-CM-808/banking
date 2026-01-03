package com.curium808.banking.dto;

import com.curium808.banking.models.User;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class UserDto {
    private Integer id;

    @NotNull(message = "le prenom ne doit pas etre vide")
    @NotEmpty(message = "le prenom ne doit pas etre vide")
    @NotBlank(message = "le prenom ne doit pas etre vide")
    private String firstName;

    @NotNull(message = "le nom ne doit pas etre vide")
    @NotEmpty(message = "le nom ne doit pas etre vide")
    @NotBlank(message = "le nom ne doit pas etre vide")
    private String lastName;

    @NotNull(message = "l'email ne doit pas etre vide")
    @NotEmpty(message = "l'email ne doit pas etre vide")
    @NotBlank(message = "l'email ne doit pas etre vide")
    @Email(message = "l'email n'est pas valid")
    private String email;

    @NotNull(message = "le mot de passe ne doit pas etre vide")
    @NotEmpty(message = "le mot de passe ne doit pas etre vide")
    @NotBlank(message = "le mot de passe ne doit pas etre vide")
    @Size(min = 8, max = 20, message = "le mot de pass doit etre entre 8 et 16 caracteres")
    private String password;

    public static UserDto fromEntity(User user) {
        // null check
        return  UserDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

    public static User toEntity(UserDto user) {
        // null check
        return  User.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }
}
