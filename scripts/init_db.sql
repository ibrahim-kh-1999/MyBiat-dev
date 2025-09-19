-- Create DB user/db if needed (used outside Docker)
CREATE DATABASE mybiat;
CREATE USER mybiat WITH ENCRYPTED PASSWORD 'mybiat';
GRANT ALL PRIVILEGES ON DATABASE mybiat TO mybiat;
