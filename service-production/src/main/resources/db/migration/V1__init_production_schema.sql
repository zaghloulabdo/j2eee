CREATE TABLE production_orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_number VARCHAR(50) NOT NULL UNIQUE,
    product_code VARCHAR(120) NOT NULL,
    quantity INT NOT NULL,
    status VARCHAR(40),
    scheduled_date TIMESTAMP
);

CREATE TABLE production_batches (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    batch_number VARCHAR(50) NOT NULL UNIQUE,
    start_time TIMESTAMP,
    end_time TIMESTAMP,
    order_id BIGINT NOT NULL,
    CONSTRAINT fk_batch_order FOREIGN KEY (order_id) REFERENCES production_orders (id)
);

CREATE TABLE production_outputs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    quantity INT,
    recorded_at TIMESTAMP,
    unit VARCHAR(20),
    batch_id BIGINT NOT NULL,
    CONSTRAINT fk_output_batch FOREIGN KEY (batch_id) REFERENCES production_batches (id)
);

CREATE TABLE quality_checks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    metric VARCHAR(80) NOT NULL,
    measured_value DOUBLE,
    status VARCHAR(30),
    checked_at TIMESTAMP,
    batch_id BIGINT NOT NULL,
    CONSTRAINT fk_quality_batch FOREIGN KEY (batch_id) REFERENCES production_batches (id)
);

