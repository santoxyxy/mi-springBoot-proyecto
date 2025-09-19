// Creamos  este archivo
package taller1.grupo.vueadmin.system.entity.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserWithRolesDto {
    private Long id;
    private String username;
    private String nickName;
    private String email;
    private boolean enabled;
    
    // Campos del rol
    private String roleName;
    private String roleCode;
}