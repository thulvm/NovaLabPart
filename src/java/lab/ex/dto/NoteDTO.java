package lab.ex.dto;

public class NoteDTO {

    private final int noteId;
    private final String projectId;
    private final String userId;
    private final String content;
    private final String createdAt;
    private final String updatedAt;

    public NoteDTO(int noteId, String projectId, String userId, String content, String createdAt, String updatedAt) {
        this.noteId = noteId;
        this.projectId = projectId;
        this.userId = userId;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getNoteId() { return noteId; }
    public String getProjectId() { return projectId; }
    public String getUserId() { return userId; }
    public String getContent() { return content; }
    public String getCreatedAt() { return createdAt; }
    public String getUpdatedAt() { return updatedAt; }
}
