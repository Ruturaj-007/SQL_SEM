CREATE TABLE Employee(
    emp_id NUMBER,
    emp_name VARCHAR(30),
    emp_email VARCHAR(30)
);

CREATE TABLE email_registry(
    Employee_email VARCHAR2(30)
);

CREATE OR REPLACE TRIGGER trg_email_registry
BEFORE INSERT ON Employee
FOR EACH ROW

DECLARE
    remp_count_number NUMBER;

BEGIN

    SELECT COUNT(*) INTO remp_count_number
    FROM email_registry
    WHERE Employee_email = :NEW.emp_email;

    IF remp_count_number > 0 THEN

        RAISE_APPLICATION_ERROR(
            -20001,
            'EMAIL ALREADY EXISTS'
        );

    ELSE

        INSERT INTO email_registry
        VALUES (:NEW.emp_email);

    END IF;

END;
/

-- TEST
INSERT INTO Employee
VALUES (1, 'RUTU', 'rutu@gmail.com');

INSERT INTO Employee
VALUES (2, 'ABC', 'rutu@gmail.com');

SELECT * FROM Employee;
SELECT * FROM email_registry;