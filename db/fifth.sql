CREATE TABLE Employee(
    emp_id NUMBER,
    emp_name VARCHAR(30),
    emp_salary NUMBER
);

INSERT INTO Employee VALUES (1, 'A', 10000);
INSERT INTO Employee VALUES (2, 'B', 20000);
INSERT INTO Employee VALUES (3, 'C', 30000);
INSERT INTO Employee VALUES (4, 'D', 40000);
INSERT INTO Employee VALUES (5, 'E', 50000);
INSERT INTO Employee VALUES (6, 'F', 60000);
INSERT INTO Employee VALUES (7, 'G', 70000);

COMMIT;

CREATE OR REPLACE TRIGGER preventBulkOperation
FOR DELETE ON Employee
COMPOUND TRIGGER

    temp_count_number NUMBER := 0;

    BEFORE STATEMENT IS
    BEGIN
        temp_count_number := 0;
    END BEFORE STATEMENT;

    AFTER EACH ROW IS
    BEGIN
        temp_count_number := temp_count_number + 1;
    END AFTER EACH ROW;

    AFTER STATEMENT IS
    BEGIN
        IF temp_count_number > 5 THEN
            RAISE_APPLICATION_ERROR(
                -20001,
                'CANNOT DELETE MORE THAN 5 RECORDS'
            );
        END IF;
    END AFTER STATEMENT;

END;
/

-- TEST 1: Delete 2 records (NO ERROR)
DELETE FROM Employee WHERE emp_id <= 2;

-- TEST 2: Delete 6 records (ERROR)
DELETE FROM Employee WHERE emp_id <= 6;

SELECT * FROM Employee;