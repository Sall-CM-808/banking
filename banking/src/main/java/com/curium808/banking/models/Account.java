package com.curium808.banking.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Account extends AbstractEntity{

    private String iban;

    @Getter
    @Setter
    private boolean active;


    @OneToOne
    @JoinColumn(name = "id_user")
    private User user;


}
