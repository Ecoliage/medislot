package fr.medislot.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "medication")
public class Medication {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "prescription_id", nullable = false)
  public Prescription prescription;
  public String medicine;
  public String dosage;
  public Integer duration;
  public java.time.Instant createdAt;
}
