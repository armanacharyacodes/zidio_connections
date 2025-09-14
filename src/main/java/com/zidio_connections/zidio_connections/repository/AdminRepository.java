package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    List<Admin> findByTargetUserId(Long targetUserId);

    List<Admin> findByAdminId(Long id);


}
