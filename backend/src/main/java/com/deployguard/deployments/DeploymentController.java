package com.deployguard.deployments;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.deployguard.projects.ProjectRepository;

@RestController
@RequestMapping("/api/v1/deployments")
public class DeploymentController {
    private final DeploymentRepository deployments;
    private final ProjectRepository projects;

    public DeploymentController(DeploymentRepository deployments, ProjectRepository projects) {
        this.deployments = deployments;
        this.projects = projects;
    }

    @GetMapping
    public List<Deployment> list() {
        return deployments.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Deployment create(@Valid @RequestBody CreateDeploymentRequest request) {
        if (!projects.existsById(request.projectId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found");
        }
        return deployments.save(new Deployment(
            request.projectId(), request.version(), request.environment(), "RECORDED"
        ));
    }

    public record CreateDeploymentRequest(
        @NotNull UUID projectId,
        @NotBlank @Size(max = 80) String version,
        @NotBlank @Size(max = 40) String environment
    ) {}
}
