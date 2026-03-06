package IdentityService.DTO;

import IdentityService.Entities.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@Getter @Setter
public class UserResponse {
    private UUID id;
    private String email;
    private Role role;
}
