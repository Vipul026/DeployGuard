package com.deployguard;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.deployguard.projects.Project;
import org.junit.jupiter.api.Test;

class DeployGuardApplicationTests {
    @Test
    void projectCanBeCreatedWithGeneratedIdentityAndTimestamp() {
        Project project = new Project("DeployGuard", "https://github.com/vipul026/DeployGuard");
        assertNotNull(project.getId());
        assertNotNull(project.getCreatedAt());
    }
}
