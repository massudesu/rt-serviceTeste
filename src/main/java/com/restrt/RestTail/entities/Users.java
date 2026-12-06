package com.restrt.RestTail.entities;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.restrt.RestTail.enums.UsersType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class Users {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false, length = 255)
    private String password;

    @Column(unique = true, length = 14)
    private String cpf;

    @Column(nullable = false, length = 50)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UsersType type;

    @Column(updatable = false)
    private LocalDateTime registerDate;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;

    @PrePersist
    void onCreate() {
        if (registerDate == null) registerDate = LocalDateTime.now();
    }
}
