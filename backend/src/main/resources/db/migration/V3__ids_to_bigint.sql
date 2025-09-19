-- Harmoniser tous les IDs et FK en BIGINT (aligné avec @Id Long côté JPA)

-- Tables principales
ALTER TABLE agency               ALTER COLUMN id TYPE BIGINT;
ALTER TABLE app_user             ALTER COLUMN id TYPE BIGINT;
ALTER TABLE account_application  ALTER COLUMN id TYPE BIGINT;
ALTER TABLE document             ALTER COLUMN id TYPE BIGINT;
ALTER TABLE audit_log            ALTER COLUMN id TYPE BIGINT;
ALTER TABLE blacklist_entry      ALTER COLUMN id TYPE BIGINT;

-- Clés étrangères / colonnes de liaison
ALTER TABLE app_user             ALTER COLUMN agency_id      TYPE BIGINT;
ALTER TABLE account_application  ALTER COLUMN agency_id      TYPE BIGINT;
ALTER TABLE account_application  ALTER COLUMN created_by     TYPE BIGINT;
ALTER TABLE document             ALTER COLUMN application_id TYPE BIGINT;
ALTER TABLE audit_log            ALTER COLUMN actor_id       TYPE BIGINT;

-- NOTE :
-- - Les SEQUENCES associées aux SERIAL sont déjà en BIGINT côté PostgreSQL,
--   donc pas besoin de recréer/altérer la séquence.
-- - Les DEFAULT nextval(...) existants restent en place après le changement de type.
