package fr.medislot.dto.prescription;

import java.util.List;

public record PrescriptionRequest(
        String patient,
        String reason,
        String doctor,
        List<MedicationRequest> medications) {
}
