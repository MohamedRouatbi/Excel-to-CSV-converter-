-- This file will be automatically executed by Spring Boot on startup
-- Note: With spring.jpa.hibernate.ddl-auto=update, tables will be created automatically
-- This file is optional and provided for reference

-- Create csv_data table
CREATE TABLE IF NOT EXISTS csv_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    file_name VARCHAR(255),
    row_number INT,
    column_name VARCHAR(255),
    cell_value TEXT,
    upload_timestamp TIMESTAMP
);

-- Create upload_history table
CREATE TABLE IF NOT EXISTS upload_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    file_name VARCHAR(255),
    total_rows INT,
    total_columns INT,
    records_saved INT,
    upload_timestamp TIMESTAMP,
    status VARCHAR(50)
);

-- Create indexes for better query performance
CREATE INDEX IF NOT EXISTS idx_csv_data_filename ON csv_data(file_name);
CREATE INDEX IF NOT EXISTS idx_csv_data_row ON csv_data(row_number);
CREATE INDEX IF NOT EXISTS idx_upload_history_timestamp ON upload_history(upload_timestamp DESC);
