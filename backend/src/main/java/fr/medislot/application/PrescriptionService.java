package fr.medislot.application;

import fr.medislot.domain.Prescription;
import fr.medislot.domain.Medication;
import fr.medislot.dto.prescription.PrescriptionRequest;
import fr.medislot.dto.prescription.PrescriptionResponse;
import fr.medislot.repository.PrescriptionRepository;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PrescriptionService {

  private final PrescriptionRepository repository;

  @Value("${medislot.frontend-url:http://localhost:8088}")
  private String frontendUrl;

  public PrescriptionService(PrescriptionRepository repository) {
    this.repository = repository;
  }

  @Transactional
  public PrescriptionResponse enregistrer(PrescriptionRequest request) {

    Prescription prescription = new Prescription();

    prescription.patient = request.patient();
    prescription.reason = request.reason();
    prescription.doctor = request.doctor();

    for (var item : request.medications()) {

      Medication medication = new Medication();

      medication.prescription = prescription;
      medication.medicine = item.medicine();
      medication.dosage = item.dosage();
      medication.duration = item.duration();

      prescription.medications.add(medication);
    }

    Prescription saved = repository.save(prescription);

    String accessUrl = frontendUrl
        + "/prescriptions/consultation/"
        + saved.accessToken;

    List<PrescriptionResponse.MedicationResponse> medications = saved.medications.stream()
        .map(m -> new PrescriptionResponse.MedicationResponse(
            m.medicine,
            m.dosage,
            m.duration))
        .toList();

    return new PrescriptionResponse(
        saved.id,
        saved.patient,
        saved.reason,
        saved.doctor,
        saved.createdAt,
        accessUrl,
        medications);
  }

  @Transactional(readOnly = true)
  public PrescriptionResponse consulter(UUID token) {

    Prescription prescription = repository.findByAccessToken(token)
        .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
            org.springframework.http.HttpStatus.NOT_FOUND,
            "Prescription introuvable"));

    String accessUrl = frontendUrl
        + "/prescriptions/consultation/"
        + prescription.accessToken;

    List<PrescriptionResponse.MedicationResponse> medications = prescription.medications.stream()
        .map(m -> new PrescriptionResponse.MedicationResponse(
            m.medicine,
            m.dosage,
            m.duration))
        .toList();

    return new PrescriptionResponse(
        prescription.id,
        prescription.patient,
        prescription.reason,
        prescription.doctor,
        prescription.createdAt,
        accessUrl,
        medications);
  }

}
