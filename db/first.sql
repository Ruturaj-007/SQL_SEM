CREATE TABLE Employee(
  emp_id      NUMBER,
  emp_name    VARCHAR(30),
  emp_salary  NUMBER  
);

CREATE OR REPLACE PROCEDURE InsertEmployee(
  p_id IN NUMBER,
  p_name IN VARCHAR2,
  p_salary IN NUMBER
)

IS 
BEGIN 
  INSERT INTO Employee
  VALUES(
    p_id, p_name, p_salary
  );
END;
/

EXEC InsertEmployee(1111, 'RUTU', 13200000)
SELECT * FROM Employee;




