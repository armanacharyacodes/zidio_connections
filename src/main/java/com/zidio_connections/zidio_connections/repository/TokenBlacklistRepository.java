package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.TokenBlacklist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenBlacklistRepository extends JpaRepository<TokenBlacklist, String> {
}
