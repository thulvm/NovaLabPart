package lab.core.dto;

import java.io.Serializable;

public class UserDTO implements Serializable {

    private final String userId;
    private final String fullName;
    private final String role;
    private final String major;

    public UserDTO(String userId, String fullName, String role, String major) {
        this.userId = userId;
        this.fullName = fullName;
        this.role = role;
        this.major = major;
    }

    public String getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getRole() { return role; }
    public String getMajor() { return major; }
    public boolean hasRole(String r) { return role.equals(r); }
}
