CREATE TABLE prescription (
    id UUID PRIMARY KEY,
    patient VARCHAR(120) NOT NULL,
    reason TEXT NOT NULL,
    doctor VARCHAR(120) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    access_token UUID NOT NULL UNIQUE
);
CREATE TABLE medication (
    id BIGSERIAL PRIMARY KEY,
    prescription_id UUID NOT NULL,
    medicine VARCHAR(200) NOT NULL,
    dosage VARCHAR(255) NOT NULL,
    duration INTEGER NOT NULL,
    created_at TIMESTAMPTZ,
    CONSTRAINT fk_medication_prescription FOREIGN KEY (prescription_id) REFERENCES prescription(id) ON DELETE CASCADE
);
CREATE INDEX medication_prescription_idx ON medication(prescription_id);
GRANT SELECT,
    INSERT,
    UPDATE,
    DELETE ON prescription,
    medication TO medislot_app;
GRANT USAGE,
    SELECT ON SEQUENCE medication_id_seq TO medislot_app;