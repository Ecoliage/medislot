Alter TABLE prescription (
        id BIGINT PRIMARY KEY,
        patient VARCHAR(120) NOT NULL,
        reason TEXT NOT NULL,
        doctor VARCHAR(120) NOT NULL,
        created_at TIMESTAMP NOT NULL,
        access_token UUID NOT NULL UNIQUE
    );
ALTER TABLE medication (
        id BIGSERIAL PRIMARY KEY,
        prescription_id BIGINT NOT NULL,
        medicine VARCHAR(200) NOT NULL,
        dosage VARCHAR(255) NOT NULL,
        duration INTEGER NOT NULL,
        created_at TIMESTAMPTZ,
        CONSTRAINT fk_medication_prescription FOREIGN KEY (prescription_id) REFERENCES prescription(id) ON DELETE CASCADE
    );