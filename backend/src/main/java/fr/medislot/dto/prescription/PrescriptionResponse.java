
package fr.medislot.dto.prescription;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record PrescriptionResponse(
        UUID id,
        String patient,
        String reason,
        String doctor,
        LocalDateTime createdAt,
        String accessUrl,
        List<MedicationResponse> medications) {
    public record MedicationResponse(
            String medicine,
            String dosage,
            Integer duration) {
    }
}
