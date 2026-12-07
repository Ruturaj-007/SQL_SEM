
-- TOPIC 8: STORED PROCEDURE WITH CURSOR
-- Copy Top 5 Highest Salary Employees


-- STEP 1: Create Employee table

CREATE TABLE Employee (
    EmpID NUMBER,
    Name VARCHAR2(50),
    Salary NUMBER
);


-- STEP 2: Insert employee records

INSERT INTO Employee VALUES (1, 'Rahul', 30000);
INSERT INTO Employee VALUES (2, 'Amit', 50000);
INSERT INTO Employee VALUES (3, 'Raj', 40000);
INSERT INTO Employee VALUES (4, 'Priya', 60000);
INSERT INTO Employee VALUES (5, 'Neha', 70000);
INSERT INTO Employee VALUES (6, 'Rohan', 35000);

COMMIT;


-- STEP 3: Create destination table

CREATE TABLE TopPerformers (
    EmpID NUMBER,
    Name VARCHAR2(50),
    Salary NUMBER
);


-- STEP 4: Create stored procedure using cursor

CREATE OR REPLACE PROCEDURE CopyTopEmployees
IS
    CURSOR emp_cursor IS
        SELECT *
        FROM Employee
        ORDER BY Salary DESC
        FETCH FIRST 5 ROWS ONLY;

    v_id Employee.EmpID%TYPE;
    v_name Employee.Name%TYPE;
    v_salary Employee.Salary%TYPE;

BEGIN
    OPEN emp_cursor;

    LOOP
        FETCH emp_cursor INTO v_id, v_name, v_salary;

        EXIT WHEN emp_cursor%NOTFOUND;

        INSERT INTO TopPerformers
        VALUES (v_id, v_name, v_salary);

    END LOOP;

    CLOSE emp_cursor;

END;
/

-- STEP 5: Execute procedure

EXEC CopyTopEmployees;


-- STEP 6: Display top 5 employees

SELECT *
FROM TopPerformers
ORDER BY Salary DESC;
