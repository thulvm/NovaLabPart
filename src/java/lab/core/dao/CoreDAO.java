package lab.core.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import lab.core.dto.ProjectDTO;
import lab.core.dto.UserDTO;
import lab.core.service.NotificationService;
import lab.core.service.ProjectService;
import lab.core.service.UserService;
import lab.core.util.DBUtil;

/** Default implementations of the core services, reading the CORE_ tables. */
public class CoreDAO implements UserService, ProjectService, NotificationService {

    public UserDTO login(String userId, String password) throws Exception {
        String sql = "SELECT userId, fullName, role, major FROM CORE_Users WHERE userId = ? AND password = ? AND active = 1";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? new UserDTO(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4)) : null;
            }
        }
    }

    @Override
    public UserDTO find(String userId) throws Exception {
        String sql = "SELECT userId, fullName, role, major FROM CORE_Users WHERE userId = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? new UserDTO(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4)) : null;
            }
        }
    }

    @Override
    public List<UserDTO> byRole(String role) throws Exception {
        List<UserDTO> list = new ArrayList<>();
        String sql = "SELECT userId, fullName, role, major FROM CORE_Users WHERE role = ? ORDER BY userId";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, role);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new UserDTO(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4)));
                }
            }
        }
        return list;
    }

    @Override
    public ProjectDTO findProject(String projectId) throws Exception {
        String sql = "SELECT projectId, title, leaderId FROM CORE_Projects WHERE projectId = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, projectId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? new ProjectDTO(rs.getString(1), rs.getString(2), rs.getString(3)) : null;
            }
        }
    }

    @Override
    public List<ProjectDTO> all() throws Exception {
        List<ProjectDTO> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
                PreparedStatement ps = c.prepareStatement("SELECT projectId, title, leaderId FROM CORE_Projects ORDER BY projectId");
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new ProjectDTO(rs.getString(1), rs.getString(2), rs.getString(3)));
            }
        }
        return list;
    }

    @Override
    public boolean isMember(String projectId, String userId) throws Exception {
        String sql = "SELECT COUNT(*) FROM CORE_ProjectMembers WHERE projectId = ? AND userId = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, projectId);
            ps.setString(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    /** Core fallback: notifications are only written to the server log until CG1 is merged. */
    @Override
    public void notify(String userId, String sourceCode, String title, String link) {
        System.out.println("[notify] " + sourceCode + " -> " + userId + ": " + title + " (" + link + ")");
    }
}
