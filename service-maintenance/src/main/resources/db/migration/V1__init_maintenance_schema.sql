CREATE TABLE maintenance_schedules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    planned_at TIMESTAMP,
    type VARCHAR(60),
    description VARCHAR(255),
    machine_id BIGINT NOT NULL
);

CREATE TABLE interventions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    started_at TIMESTAMP,
    finished_at TIMESTAMP,
    status VARCHAR(60),
    description VARCHAR(255),
    schedule_id BIGINT NOT NULL,
    CONSTRAINT fk_intervention_schedule FOREIGN KEY (schedule_id) REFERENCES maintenance_schedules (id)
);

CREATE TABLE parts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reference VARCHAR(60) NOT NULL UNIQUE,
    designation VARCHAR(120),
    quantity_available INT
);

CREATE TABLE intervention_parts (
    intervention_id BIGINT NOT NULL,
    part_id BIGINT NOT NULL,
    PRIMARY KEY (intervention_id, part_id),
    CONSTRAINT fk_intervention_parts_intervention FOREIGN KEY (intervention_id) REFERENCES interventions (id),
    CONSTRAINT fk_intervention_parts_part FOREIGN KEY (part_id) REFERENCES parts (id)
);

CREATE TABLE downtime_events (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    started_at TIMESTAMP,
    ended_at TIMESTAMP,
    reason VARCHAR(120),
    machine_id BIGINT NOT NULL
);

