package lab.core.dto;

public class ProjectDTO {

    private final String projectId;
    private final String title;
    private final String leaderId;

    public ProjectDTO(String projectId, String title, String leaderId) {
        this.projectId = projectId;
        this.title = title;
        this.leaderId = leaderId;
    }

    public String getProjectId() { return projectId; }
    public String getTitle() { return title; }
    public String getLeaderId() { return leaderId; }
}
