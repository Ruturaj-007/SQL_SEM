t
-- TOPIC 7: PERFORMANCE COMPARISON BEFORE AND AFTER INDEXING


-- STEP 1: Create Employee table

CREATE TABLE Employee (
    EmpID NUMBER,
    Name VARCHAR2(50),
    Email VARCHAR2(100),
    Salary NUMBER
);


-- STEP 2: Insert 50,000 records

INSERT INTO Employee
SELECT
    LEVEL,
    'Employee' || LEVEL,
    'emp' || LEVEL || '@gmail.com',
    20000 + MOD(LEVEL, 50000)
FROM DUAL
CONNECT BY LEVEL <= 50000;

COMMIT;


-- STEP 3: Check total records

SELECT COUNT(*) FROM Employee;


-- STEP 4: Search BEFORE indexing

SELECT *
FROM Employee
WHERE Email = 'emp25000@gmail.com';


-- STEP 5: Check execution plan BEFORE indexing

EXPLAIN PLAN FOR
SELECT *
FROM Employee
WHERE Email = 'emp25000@gmail.com';

SELECT *
FROM TABLE(DBMS_XPLAN.DISPLAY);


-- STEP 6: Create B-Tree index on Email

CREATE INDEX idx_email
ON Employee(Email);


-- STEP 7: Gather table statistics

BEGIN
    DBMS_STATS.GATHER_TABLE_STATS(
        USER,
        'EMPLOYEE'
    );
END;
/


-- STEP 8: Search AFTER indexing

SELECT *
FROM Employee
WHERE Email = 'emp25000@gmail.com';


-- STEP 9: Check execution plan AFTER indexing

EXPLAIN PLAN FOR
SELECT *
FROM Employee
WHERE Email = 'emp25000@gmail.com';

SELECT *
FROM TABLE(DBMS_XPLAN.DISPLAY);


-- STEP 10: Enable execution timing

SET TIMING ON;


-- STEP 11: Execute lookup query and observe time

SELECT *
FROM Employee
WHERE Email = 'emp25000@gmail.com';
