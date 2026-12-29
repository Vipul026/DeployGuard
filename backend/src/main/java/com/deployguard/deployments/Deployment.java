package com.deployguard.deployments;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "deployments")
public class Deployment {
    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID projectId;

    @Column(nullable = false, length = 80)
    private String version;

    @Column(nullable = false, length = 40)
    private String environment;

    @Column(nullable = false, length = 30)
    private String status;

    @Column(nullable = false)
    private Instant createdAt;

    protected Deployment() {}

    public Deployment(UUID projectId, String version, String environment, String status) {
        this.id = UUID.randomUUID();
        this.projectId = projectId;
        this.version = version;
        this.environment = environment;
        this.status = status;
        this.createdAt = Instant.now();
    }

    public UUID getId() { return id; }
    public UUID getProjectId() { return projectId; }
    public String getVersion() { return version; }
    public String getEnvironment() { return environment; }
    public String getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
