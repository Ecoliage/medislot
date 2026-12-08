package fr.medislot.repository;

import fr.medislot.domain.Prescription;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository
        extends JpaRepository<Prescription, UUID> {

    java.util.Optional<Prescription> findByAccessToken(UUID accessToken);
}
