CREATE TABLE services (
    id           VARCHAR(36)       PRIMARY KEY,
    created_at   TIMESTAMP         NOT NULL,
    updated_at   TIMESTAMP         NOT NULL,
    deleted_at   TIMESTAMP,                      -- NULL = active, value = soft deleted
    name         VARCHAR(255),
    price        DOUBLE PRECISION,
    duration     INTEGER,
    description  VARCHAR(255),
    is_active    BOOLEAN
);