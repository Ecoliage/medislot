package fr.medislot.api;

import fr.medislot.dto.prescription.PrescriptionRequest;
import fr.medislot.dto.prescription.PrescriptionResponse;
import fr.medislot.application.PrescriptionService;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    /**
     * Enregistrer une prescription.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrescriptionResponse enregistrer(
            @RequestBody PrescriptionRequest request) {

        return prescriptionService.enregistrer(request);
    }

    /**
     * Consulter une prescription avec son token.
     */
    @GetMapping("/consultation/{token}")
    public PrescriptionResponse consulter(
            @PathVariable UUID token) {

        return prescriptionService.consulter(token);
    }
}
