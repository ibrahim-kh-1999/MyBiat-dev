-- V1__init.sql
CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE agency (
  id SERIAL PRIMARY KEY,
  code VARCHAR(20) UNIQUE NOT NULL,
  name VARCHAR(100) NOT NULL
);

CREATE TABLE app_user (
  id SERIAL PRIMARY KEY,
  email VARCHAR(180) UNIQUE NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  full_name VARCHAR(150) NOT NULL,
  role VARCHAR(30) NOT NULL,
  agency_id INTEGER REFERENCES agency(id),
  created_at TIMESTAMP DEFAULT now()
);

CREATE TABLE account_application (
  id SERIAL PRIMARY KEY,
  status VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
  agency_id INTEGER REFERENCES agency(id),
  created_by INTEGER REFERENCES app_user(id),
  civility VARCHAR(10),
  last_name VARCHAR(100),
  first_name VARCHAR(100),
  maiden_name VARCHAR(100),
  email VARCHAR(180),
  confirm_email VARCHAR(180),
  existing_client BOOLEAN,
  id_type VARCHAR(30),
  id_number VARCHAR(80),
  id_issued_date DATE,
  id_expiry_date DATE,
  birth_date DATE,
  birth_place VARCHAR(120),
  nationality VARCHAR(80),
  address_line VARCHAR(200),
  city VARCHAR(100),
  postal_code VARCHAR(20),
  phone VARCHAR(30),
  employment_status VARCHAR(40),
  employer VARCHAR(150),
  monthly_income NUMERIC(12,3),
  pep BOOLEAN DEFAULT FALSE,
  fatca BOOLEAN DEFAULT FALSE,
  risk_score NUMERIC(5,2) DEFAULT 0,
  encrypted_cin BYTEA,
  created_at TIMESTAMP DEFAULT now(),
  updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE document (
  id SERIAL PRIMARY KEY,
  application_id INTEGER REFERENCES account_application(id) ON DELETE CASCADE,
  type VARCHAR(40) NOT NULL, -- CIN_FRONT, CIN_BACK, PAYSLIP, ADDRESS_PROOF
  object_key VARCHAR(255) NOT NULL,
  size_bytes BIGINT,
  sha256 VARCHAR(64),
  uploaded_at TIMESTAMP DEFAULT now()
);

CREATE TABLE audit_log (
  id SERIAL PRIMARY KEY,
  actor_id INTEGER REFERENCES app_user(id),
  action VARCHAR(80) NOT NULL,
  entity VARCHAR(80),
  entity_id VARCHAR(80),
  details TEXT,
  created_at TIMESTAMP DEFAULT now()
);

CREATE TABLE blacklist_entry (
  id SERIAL PRIMARY KEY,
  id_number VARCHAR(80) UNIQUE NOT NULL,
  full_name VARCHAR(150),
  reason TEXT,
  created_at TIMESTAMP DEFAULT now()
);

CREATE INDEX idx_blacklist_id_number ON blacklist_entry(id_number);
