package com.deployguard.projects;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    private UUID id;

    @Column(nullable = false, unique = true, length = 120)
    private String name;

    @Column(length = 500)
    private String repositoryUrl;

    @Column(nullable = false)
    private Instant createdAt;

    protected Project() {}

    public Project(String name, String repositoryUrl) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.repositoryUrl = repositoryUrl;
        this.createdAt = Instant.now();
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getRepositoryUrl() { return repositoryUrl; }
    public Instant getCreatedAt() { return createdAt; }
}
