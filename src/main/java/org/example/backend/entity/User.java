package org.example.backend.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

@EqualsAndHashCode(callSuper = true)
@Entity
@Slf4j
@Data
public class User extends BaseEntity {
    private String username;
    private String password;
    private String phone;


    @Enumerated(EnumType.STRING)
    private UserType Role;
    public enum UserType{
        ADMIN,
        USER,
        CLIENT
    };
}
