-- V3__update_passwords.sql
-- Mettre à jour les mots de passe pour tous les utilisateurs pour correspondre au hash BCrypt attendu
-- Mot de passe : admin123

-- Admin Agences
UPDATE app_user
SET password_hash = '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK'
WHERE email = 'admin1@mybiat.tn';

UPDATE app_user
SET password_hash = '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK'
WHERE email = 'admin2@mybiat.tn';

-- Super Admin
UPDATE app_user
SET password_hash = '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK'
WHERE email = 'super@mybiat.tn';

-- Clients Démo
UPDATE app_user
SET password_hash = '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK'
WHERE email = 'client1@mybiat.tn';

UPDATE app_user
SET password_hash = '$2a$10$8msp2t3o6e8z5kq2NqGz..8H0T.TCk7wHjo8KJx1QGmB4Ta92J0yK'
WHERE email = 'client2@mybiat.tn';
