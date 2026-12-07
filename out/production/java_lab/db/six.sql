
-- TOPIC 6: INDEX CREATION AND QUERY PERFORMANCE

-- STEP 1: Create Employee table

CREATE TABLE Employee_Index_Demo (
    EmpID NUMBER,
    EmpName VARCHAR2(50),
    Email VARCHAR2(100),
    Salary NUMBER
);


-- STEP 2: Insert 50,000 records automatically

INSERT INTO Employee_Index_Demo
SELECT
    LEVEL,
    'Employee' || LEVEL,
    'emp' || LEVEL || '@gmail.com',
    20000 + MOD(LEVEL, 50000)
FROM DUAL
CONNECT BY LEVEL <= 50000;

COMMIT;


-- STEP 3: Check total records

SELECT COUNT(*)
FROM Employee_Index_Demo;


-- STEP 4: Search WITHOUT an index

SELECT *
FROM Employee_Index_Demo
WHERE Email = 'emp25000@gmail.com';


-- STEP 5: Check execution plan BEFORE index

EXPLAIN PLAN FOR
SELECT *
FROM Employee_Index_Demo
WHERE Email = 'emp25000@gmail.com';

SELECT *
FROM TABLE(DBMS_XPLAN.DISPLAY);


-- STEP 6: Create index on Email column

CREATE INDEX idx_employee_email
ON Employee_Index_Demo(Email);


-- STEP 7: Gather table statistics

BEGIN
    DBMS_STATS.GATHER_TABLE_STATS(
        USER,
        'EMPLOYEE_INDEX_DEMO'
    );
END;
/


-- STEP 8: Search WITH an index

SELECT *
FROM Employee_Index_Demo
WHERE Email = 'emp25000@gmail.com';


-- STEP 9: Check execution plan AFTER index

EXPLAIN PLAN FOR
SELECT *
FROM Employee_Index_Demo
WHERE Email = 'emp25000@gmail.com';

SELECT *
FROM TABLE(DBMS_XPLAN.DISPLAY);


-- STEP 10: Enable query execution timing

SET TIMING ON;

SELECT *
FROM Employee_Index_Demo
WHERE Email = 'emp25000@gmail.com';
