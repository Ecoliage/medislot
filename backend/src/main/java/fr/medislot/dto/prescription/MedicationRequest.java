package fr.medislot.dto.prescription;

public record MedicationRequest(
        String medicine,
        String dosage,
        Integer duration) {
}
