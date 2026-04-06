package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "u_id")
    private Integer userId;
    @Column(name = "u_name",unique = true,nullable = false)
    private String userName;
    @Column(name = "u_mail",unique = true,nullable = false)
    private String email;

    public User(String userName,String email)
    {
        this.userName = userName;
        this.email = email;

    }
}
