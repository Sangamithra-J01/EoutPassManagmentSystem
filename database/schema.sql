-- Create Database
CREATE DATABASE IF NOT EXISTS eoutpass_db;
USE eoutpass_db;

-- Users Table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    hostel_block VARCHAR(50),
    room_number VARCHAR(50),
    is_active BOOLEAN DEFAULT true,
    fcm_token TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Outpass Requests Table
CREATE TABLE outpass_requests (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL,
    warden_id BIGINT,
    from_date_time TIMESTAMP NOT NULL,
    to_date_time TIMESTAMP NOT NULL,
    reason TEXT NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    warden_remarks TEXT,
    qr_code LONGTEXT,
    entry_time TIMESTAMP,
    exit_time TIMESTAMP,
    entry_verified BOOLEAN DEFAULT false,
    document_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES users(id),
    FOREIGN KEY (warden_id) REFERENCES users(id)
);

-- Create Indexes
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role);
CREATE INDEX idx_outpass_student ON outpass_requests(student_id);
CREATE INDEX idx_outpass_warden ON outpass_requests(warden_id);
CREATE INDEX idx_outpass_status ON outpass_requests(status);
CREATE INDEX idx_outpass_qr ON outpass_requests(qr_code(50));
