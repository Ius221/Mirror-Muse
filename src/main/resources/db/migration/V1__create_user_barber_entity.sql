CREATE TABLE users
(
    id           VARCHAR(36) PRIMARY KEY,
    name         VARCHAR(255)         NOT NULL,
    age          INTEGER              NOT NULL,
    email        VARCHAR(255)         NOT NULL,
    is_active    BOOLEAN default true NOT NULL,
    gender       VARCHAR(255)         NOT NULL, -- Gender enum (EnumType.STRING)
    phone_number BIGINT               NOT NULL,
    roles        VARCHAR(255)         NOT NULL, -- Roles enum (EnumType.STRING)
    created_at   TIMESTAMP            NOT NULL,
    updated_at   TIMESTAMP            NOT NULL
);

CREATE TABLE barbers
(
    id              VARCHAR(36) PRIMARY KEY,
    created_at      TIMESTAMP NOT NULL,
    updated_at      TIMESTAMP NOT NULL,
    experience_year INTEGER,
    user_id         VARCHAR(36) UNIQUE, -- one-to-one with users
    CONSTRAINT fk_barbers_user
        FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE barber_specialists
(
    barber_id  VARCHAR(36)  NOT NULL,
    specialist VARCHAR(255) NOT NULL,
    PRIMARY KEY (barber_id, specialist),
    CONSTRAINT fk_barber_specialists_barber
        FOREIGN KEY (barber_id) REFERENCES barbers (id) ON DELETE CASCADE
);