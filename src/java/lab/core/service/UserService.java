package lab.core.service;

import java.util.List;
import lab.core.dto.UserDTO;

/** Read-only access to users for every part. */
public interface UserService {

    UserDTO find(String userId) throws Exception;

    List<UserDTO> byRole(String role) throws Exception;
}
