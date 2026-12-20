CREATE TABLE distributors (
    row_key BIGSERIAL PRIMARY KEY,
    ref VARCHAR(10) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE pharmacists (
    row_key BIGSERIAL PRIMARY KEY,
    ref VARCHAR(12) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE dispatch_preferences (
    row_key BIGSERIAL PRIMARY KEY,
    ref VARCHAR(13) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE partner_details (
    row_key BIGSERIAL PRIMARY KEY,
    pan VARCHAR(10),
    aadhaar_number VARCHAR(12),
    phone_number VARCHAR(13),
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);
