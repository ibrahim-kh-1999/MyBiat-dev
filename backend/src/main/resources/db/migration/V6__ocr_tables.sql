create table if not exists ocr_extraction (
    id bigserial primary key,
    created_at timestamptz default now(),
    filename varchar(255),
    cin varchar(20),
    first_name varchar(120),
    last_name varchar(120),
    birth_date date,
    raw_text text
    );
