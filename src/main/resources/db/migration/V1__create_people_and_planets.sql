CREATE TABLE IF NOT EXISTS planets (
    id         SERIAL PRIMARY KEY,
    name       VARCHAR(255) NOT NULL UNIQUE,
    climate    VARCHAR(255) NOT NULL,
    terrain    VARCHAR(255) NOT NULL,
    population VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS people (
    id         SERIAL PRIMARY KEY,
    name       VARCHAR(255) NOT NULL UNIQUE,
    height     VARCHAR(50)  NOT NULL,
    mass       VARCHAR(50)  NOT NULL,
    hair_color VARCHAR(100) NOT NULL,
    birth_year VARCHAR(50)  NOT NULL,
    gender     VARCHAR(50)  NOT NULL,
    homeworld  VARCHAR(255) NOT NULL
);
