CREATE TABLE partner_refs (
    row_key BIGSERIAL PRIMARY KEY,
    ref VARCHAR(13) NOT NULL
);

CREATE TABLE partner_details (
    row_key BIGSERIAL PRIMARY KEY,
    pan VARCHAR(10),
    aadhaar_number VARCHAR(12),
    phone_number VARCHAR(13)
);
