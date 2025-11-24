CREATE TABLE machines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    status VARCHAR(50),
    location VARCHAR(120)
);

CREATE TABLE equipments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    type VARCHAR(80),
    description VARCHAR(120),
    machine_id BIGINT NOT NULL,
    CONSTRAINT fk_equipment_machine FOREIGN KEY (machine_id) REFERENCES machines (id)
);

CREATE TABLE sensors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(60) NOT NULL,
    type VARCHAR(60),
    unit VARCHAR(20),
    equipment_id BIGINT NOT NULL,
    CONSTRAINT fk_sensor_equipment FOREIGN KEY (equipment_id) REFERENCES equipments (id)
);

CREATE TABLE parameters (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(80) NOT NULL,
    value VARCHAR(255),
    sensor_id BIGINT NOT NULL,
    CONSTRAINT fk_parameter_sensor FOREIGN KEY (sensor_id) REFERENCES sensors (id)
);

