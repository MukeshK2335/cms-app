package com.cms.model;

import com.cms.enums.IncidentStatus;
import com.cms.enums.IncidentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Getter
@Setter
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; // findById(id)

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private IncidentType incidentType; // findByIncidentType(type) -- List<Incident>

    @Column(name = "progress_details")
    private String progressDetails;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private IncidentStatus incidentStatus; //findByIncidentStatus(status) -- List<Incident>

    @CreationTimestamp
    @Column(updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

    @ManyToOne
    private Officer officer;
}