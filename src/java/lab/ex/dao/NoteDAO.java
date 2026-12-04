package lab.ex.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import lab.core.util.Clock;
import lab.core.util.DBUtil;
import lab.ex.dto.NoteDTO;

/**
 * Example part EX: full CRUD on EX_Notes. Only touches tables that start with EX_,
 * always with PreparedStatement, connection only through DBUtil.
 */
public class NoteDAO {

    public static final int PAGE_SIZE = 10;

    private NoteDTO map(ResultSet rs) throws Exception {
        Timestamp up = rs.getTimestamp("updatedAt");
        return new NoteDTO(rs.getInt("noteId"), rs.getString("projectId"), rs.getString("userId"),
                rs.getString("content"), rs.getTimestamp("createdAt").toString(), up == null ? "" : up.toString());
    }

    /** READ: search by keyword inside one project, one page at a time (page starts at 1). */
    public List<NoteDTO> search(String projectId, String keyword, int page) throws Exception {
        List<NoteDTO> list = new ArrayList<>();
        String sql = "SELECT noteId, projectId, userId, content, createdAt, updatedAt FROM EX_Notes"
                + " WHERE projectId = ? AND content LIKE ? ORDER BY noteId DESC"
                + " OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, projectId);
            ps.setString(2, "%" + keyword + "%");
            ps.setInt(3, (page - 1) * PAGE_SIZE);
            ps.setInt(4, PAGE_SIZE);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }

    /** READ: number of rows matching the same search, used to compute the number of pages. */
    public int count(String projectId, String keyword) throws Exception {
        String sql = "SELECT COUNT(*) FROM EX_Notes WHERE projectId = ? AND content LIKE ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, projectId);
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    /** READ: one note, or null. */
    public NoteDTO find(int noteId) throws Exception {
        String sql = "SELECT noteId, projectId, userId, content, createdAt, updatedAt FROM EX_Notes WHERE noteId = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, noteId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    /** CREATE */
    public void insert(String projectId, String userId, String content) throws Exception {
        String sql = "INSERT INTO EX_Notes (projectId, userId, content, createdAt) VALUES (?, ?, ?, ?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, projectId);
            ps.setString(2, userId);
            ps.setString(3, content);
            ps.setTimestamp(4, Timestamp.valueOf(Clock.now()));
            ps.executeUpdate();
        }
    }

    /** UPDATE: only the owner, the owner check is in the SQL, not only in the page. */
    public boolean update(int noteId, String userId, String content) throws Exception {
        String sql = "UPDATE EX_Notes SET content = ?, updatedAt = ? WHERE noteId = ? AND userId = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, content);
            ps.setTimestamp(2, Timestamp.valueOf(Clock.now()));
            ps.setInt(3, noteId);
            ps.setString(4, userId);
            return ps.executeUpdate() > 0;
        }
    }

    /** DELETE: only the owner. */
    public boolean delete(int noteId, String userId) throws Exception {
        try (Connection c = DBUtil.getConnection();
                PreparedStatement ps = c.prepareStatement("DELETE FROM EX_Notes WHERE noteId = ? AND userId = ?")) {
            ps.setInt(1, noteId);
            ps.setString(2, userId);
            return ps.executeUpdate() > 0;
        }
    }
}
