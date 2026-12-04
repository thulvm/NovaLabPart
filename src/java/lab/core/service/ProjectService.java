package lab.core.service;

import java.util.List;
import lab.core.dto.ProjectDTO;

/** Projects and their members. DA1 will register a full implementation; the core one reads CORE_ tables. */
public interface ProjectService {

    ProjectDTO findProject(String projectId) throws Exception;

    List<ProjectDTO> all() throws Exception;

    boolean isMember(String projectId, String userId) throws Exception;
}
