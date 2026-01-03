package com.curium808.banking.dto;

import com.curium808.banking.models.Account;
import com.curium808.banking.models.Adress;
import com.curium808.banking.models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class AddressDto {
    private Integer id;

    private String street;

    private Integer houseNumber;

    private Integer zipCode;

    private String city;

    private String country;

    private Integer UserId;

    public static AddressDto fromEntity(Adress address) {
        return AddressDto.builder()
                .id(address.getId())
                .street(address.getStreet())
                .houseNumber(address.getHouseNumber())
                .zipCode(address.getZipCode())
                .city(address.getCity())
                .country(address.getCountry())
                .UserId(address.getUser().getId())
                .build();
    }

    public static Adress toEntity(AddressDto address) {
        return Adress.builder()
                .id(address.getId())
                .street(address.getStreet())
                .houseNumber(address.getHouseNumber())
                .zipCode(address.getZipCode())
                .city(address.getCity())
                .country(address.getCountry())
                .user(User.builder().id(address.getUserId()).build())
                .build();
    }
}
