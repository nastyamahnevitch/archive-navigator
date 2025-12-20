CREATE TABLE IF NOT EXISTS users (
                                     id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    last_name VARCHAR(255) NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    middle_name VARCHAR(255),
    phone VARCHAR(64),
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    enabled BOOLEAN NOT NULL DEFAULT TRUE
    );

CREATE TABLE IF NOT EXISTS case_files (
                                          id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    organization VARCHAR(255) NOT NULL,
    title VARCHAR(255) NOT NULL,
    case_number VARCHAR(100) NOT NULL,
    start_date DATE,
    end_date DATE,
    storage_location VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_case_org_number UNIQUE (organization, case_number)
    );

CREATE TABLE IF NOT EXISTS documents (
                                         id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    sender VARCHAR(255) NOT NULL,
    doc_type VARCHAR(100) NOT NULL,
    subject VARCHAR(500) NOT NULL,
    document_date DATE,
    outgoing_number VARCHAR(100)
    );

CREATE TABLE IF NOT EXISTS document_cards (
                                              id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
    incoming_number VARCHAR(100) NOT NULL,
    registration_date DATE NOT NULL,
    pages_count INTEGER,
    status VARCHAR(100) NOT NULL,
    case_file_id UUID NOT NULL REFERENCES case_files(id),
    document_id UUID NOT NULL UNIQUE REFERENCES documents(id),
    CONSTRAINT uk_document_cards_incoming UNIQUE (incoming_number)
    );
