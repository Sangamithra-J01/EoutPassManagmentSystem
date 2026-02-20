-- Sample Data for Testing

-- Insert Sample Users
-- Password for all: password123 (BCrypt encoded: $2a$10$...)

-- Admin User
INSERT INTO users (name, email, password, role, hostel_block, room_number, is_active)
VALUES ('Admin User', 'admin@eoutpass.com', '$2a$10$Y...',  'ADMIN', 'A', 'Admin', true);

-- Warden Users
INSERT INTO users (name, email, password, role, hostel_block, room_number, is_active)
VALUES ('Warden One', 'warden1@eoutpass.com', '$2a$10$Y...', 'WARDEN', 'A', 'Office1', true);

INSERT INTO users (name, email, password, role, hostel_block, room_number, is_active)
VALUES ('Warden Two', 'warden2@eoutpass.com', '$2a$10$Y...', 'WARDEN', 'B', 'Office2', true);

-- Security Personnel
INSERT INTO users (name, email, password, role, hostel_block, room_number, is_active)
VALUES ('Security Gate', 'security@eoutpass.com', '$2a$10$Y...', 'SECURITY', null, 'Gate', true);

-- Student Users
INSERT INTO users (name, email, password, role, hostel_block, room_number, is_active)
VALUES ('Student One', 'student1@eoutpass.com', '$2a$10$Y...', 'STUDENT', 'A', '101', true);

INSERT INTO users (name, email, password, role, hostel_block, room_number, is_active)
VALUES ('Student Two', 'student2@eoutpass.com', '$2a$10$Y...', 'STUDENT', 'A', '102', true);

INSERT INTO users (name, email, password, role, hostel_block, room_number, is_active)
VALUES ('Student Three', 'student3@eoutpass.com', '$2a$10$Y...', 'STUDENT', 'B', '201', true);
