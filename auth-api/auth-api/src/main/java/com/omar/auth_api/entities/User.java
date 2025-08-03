package com.omar.auth_api.entities;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.persistence.*;

import lombok.*;
import lombok.experimental.FieldDefaults;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Table(name = "users")
@Entity
@Getter
@Setter
@Data
@Builder
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    @Schema(description = "User ID", example = "")
    UUID id;

    @Column(nullable = false)
    @Schema(description = "User Full Name", example = "Omar Abdulrahman AlMayouf")
    String fullName;

    @Column(unique = true, length = 100, nullable = false)
    @Schema(description = "User Email", example = "O.AlMayouf@takamol.sa")
    String email;

    @Column(nullable = false)
    @Schema(description = "User Password", example = "Qwerty1234")
    String pass;

    @CreationTimestamp
    @Column(updatable = false, name = "created_at")
    @Schema(description = "Date of Creation", example = "03-08-2025")
    Date createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    @Schema(description = "Date of Update", example = "03-09-2025")
    Date updatedAt;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getUsername() {
        return getEmail();
    }

    @Override
    public String getPassword() {
        return getPass();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}