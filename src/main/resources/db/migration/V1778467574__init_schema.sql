CREATE TABLE IF NOT EXISTS address(
    id uuid PRIMARY KEY,
    street VARCHAR(80) NOT NULL,
    number VARCHAR(6) NOT NULL,
    neighborhood VARCHAR(60) NOT NULL,
    city VARCHAR(50) NOT NULL,
    state VARCHAR(2) NOT NULL,
    zip_code VARCHAR(9) NOT NULL
);

CREATE TABLE IF NOT EXISTS attorney(
    id uuid PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    nationality VARCHAR(80) NOT NULL,
    gender VARCHAR(20) NOT NULL,
    marital_status VARCHAR(30) NOT NULL,
    oab_number VARCHAR(10) NOT NULL,
    oab_state VARCHAR(2) NOT NULL,
    address_id UUID NOT NULL,

    FOREIGN KEY (address_id) REFERENCES address(id),

    CONSTRAINT uq_lawyer_oab UNIQUE (oab_number, oab_state)
);