-- V2__seed.sql
INSERT INTO agency(code, name) VALUES ('001', 'Agence Centre-Ville'), ('002', 'Agence Lac 2');

-- password: admin123
INSERT INTO app_user(email, password_hash, full_name, role, agency_id)
VALUES
 ('admin1@mybiat.tn', '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK', 'Admin Agence 001', 'ROLE_BRANCH_ADMIN', 1),
 ('admin2@mybiat.tn', '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK', 'Admin Agence 002', 'ROLE_BRANCH_ADMIN', 2),
 ('super@mybiat.tn', '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK', 'Super Admin', 'ROLE_SUPERADMIN', NULL);

-- clients demo
INSERT INTO app_user(email, password_hash, full_name, role, agency_id)
VALUES
 ('client1@mybiat.tn', '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK', 'Client Démo 1', 'ROLE_CLIENT', 1),
 ('client2@mybiat.tn', '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK', 'Client Démo 2', 'ROLE_CLIENT', 2);
