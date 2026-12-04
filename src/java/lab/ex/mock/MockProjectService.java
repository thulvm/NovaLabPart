package lab.ex.mock;

import java.util.Arrays;
import java.util.List;
import lab.core.dto.ProjectDTO;
import lab.core.service.ProjectService;

/**
 * Example of a mock: fixed data so a part can be built before the real service exists.
 * To use it on your own machine only, point lab.core.service.ProjectService to this class
 * in src/java/services.properties, and do not commit that change.
 */
public class MockProjectService implements ProjectService {

    @Override
    public ProjectDTO findProject(String projectId) {
        return all().stream().filter(p -> p.getProjectId().equals(projectId)).findFirst().orElse(null);
    }

    @Override
    public List<ProjectDTO> all() {
        return Arrays.asList(new ProjectDTO("P01", "Energy monitoring", "s01"), new ProjectDTO("P02", "Edge camera", "s05"));
    }

    @Override
    public boolean isMember(String projectId, String userId) {
        return true;
    }
}
