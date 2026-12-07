CREATE TABLE Employee(
    emp_id NUMBER,
    emp_name VARCHAR(30),
    emp_salary NUMBER,
    emp_age NUMBER
);

CREATE OR REPLACE TRIGGER CheckEmployee
BEFORE INSERT OR UPDATE ON Employee
FOR EACH ROW

BEGIN

    IF :NEW.emp_salary < 10000 THEN

        RAISE_APPLICATION_ERROR(
            -20001,
            'Salary is below 10,000'
        );

    ELSIF :NEW.emp_age < 18 THEN

        RAISE_APPLICATION_ERROR(
            -20002,
            'Employee age must be 18 or above'
        );

    END IF;

END;
/

-- TEST 1: Valid employee
INSERT INTO Employee
VALUES (1, 'RUTU', 50000, 22);

-- TEST 2: Invalid salary
INSERT INTO Employee
VALUES (2, 'ABC', 5000, 22);

-- TEST 3: Invalid age
INSERT INTO Employee
VALUES (3, 'XYZ', 50000, 16);

SELECT * FROM Employee;