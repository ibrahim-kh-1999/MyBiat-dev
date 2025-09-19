-- Aligner risk_score avec le type Java Double (double precision en PG)
ALTER TABLE account_application
ALTER COLUMN risk_score TYPE double precision
  USING risk_score::double precision;
