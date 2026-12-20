package com.example.isaacapp.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("APP_USERS")
public class UserAccount {
    
    @Id
    @Column("USRE_ID")
    private Long userId;

    @Column("USERNAME")
    private  String Username;

    @Column
    private String passwordHash;

    @Column("ROLE")
    private String role;
}
