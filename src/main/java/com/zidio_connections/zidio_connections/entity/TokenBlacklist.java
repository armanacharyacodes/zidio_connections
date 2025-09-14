package com.zidio_connections.zidio_connections.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "token_blacklist")
public class TokenBlacklist {
    @Id
    private String jti;
    private Instant expiry;
}
