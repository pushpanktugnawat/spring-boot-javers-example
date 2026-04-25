CREATE TABLE IF NOT EXISTS my_address
(
    id           BIGINT       NOT NULL AUTO_INCREMENT,
    address_line VARCHAR(255) NULL,
    street       VARCHAR(255) NULL,
    postal_code  BIGINT       NULL,
    CONSTRAINT pk_my_address PRIMARY KEY (id)
);

ALTER TABLE my_employee ADD COLUMN address_id BIGINT;

ALTER TABLE my_employee
    ADD CONSTRAINT FK_MY_EMPLOYEE_ON_ADDRESS FOREIGN KEY (address_id) REFERENCES my_address (id);
