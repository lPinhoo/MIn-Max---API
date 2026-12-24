CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE users (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    nm_user VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    fl_active BOOLEAN NOT NULL
);

