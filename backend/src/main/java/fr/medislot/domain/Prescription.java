package fr.medislot.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;

@Entity
@Table(name = "prescription")
public class Prescription {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(nullable = false, updatable = false)
  public UUID id;

  public String patient;
  public String reason;
  public String doctor;

  @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true)
  public List<Medication> medications = new ArrayList<>();

  @Column(nullable = false, unique = true)
  public UUID accessToken;

  public LocalDateTime createdAt;

  @PrePersist
  public void onCreate() {
    createdAt = LocalDateTime.now();

    if (accessToken == null) {
      accessToken = UUID.randomUUID();
    }
  }
}
