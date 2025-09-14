package com.zidio_connections.zidio_connections.dto;

import com.zidio_connections.zidio_connections.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private Long id;
    private String userName;
    private String userEmail;
    private String password;
    private Role role;
    private boolean active;

}
