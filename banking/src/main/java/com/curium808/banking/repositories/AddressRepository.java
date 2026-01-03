package com.curium808.banking.repositories;

import com.curium808.banking.models.Adress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Adress, Integer> {
}
