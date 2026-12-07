CREATE TABLE Employee(
  emp_id      NUMBER,
  emp_name    VARCHAR(30),
  emp_salary  NUMBER  
);

INSERT INTO Employee VALUES 
(1, 'A', 100),
(2, 'B', 200),
(3, 'C', 300),
(4, 'D', 400),
(5, 'E', 500);

COMMIT;

CREATE OR REPLACE FUNCTION HighPaidEmployee(
  p_id1 IN NUMBER,
  p_id2 IN NUMBER
)

RETURN VARCHAR2
IS 
  temp_var_salary1 NUMBER; 
  temp_var_salary2 NUMBER;
  temp_var_name    VARCHAR2(50);

BEGIN 

  SELECT emp_salary INTO temp_var_salary1
  FROM Employee 
  WHERE emp_id = p_id1;

  SELECT emp_salary INTO temp_var_salary2
  FROM Employee
  WHERE emp_id = p_id2;

  IF temp_var_salary1 > temp_var_salary2 THEN 
      SELECT emp_name INTO temp_var_name 
      FROM Employee 
      WHERE emp_id = p_id1;
  ELSE
      SELECT emp_name INTO temp_var_name
      FROM Employee 
      WHERE emp_id = p_id2;
    END IF;
  
    RETURN temp_var_name;
  
  END;
  /

  SELECT HighPaidEmployee(1, 2)
  FROM DUAL;

  SELECT * FROM Employee;
  









