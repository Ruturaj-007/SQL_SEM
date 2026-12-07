CREATE TABLE Employee(
  emp_id NUMBER,
  emp_name VARCHAR(30),
  emp_salary NUMBER
);

INSERT INTO Employee VALUES (1, 'RUTU', 50000);
COMMIT;

CREATE OR REPLACE PROCEDURE UpdateSalary(
  p_id IN NUMBER,
  p_salary IN NUMBER,
  p_message OUT VARCHAR2
)
IS
  temp_var_name VARCHAR2(30);

BEGIN

  SELECT emp_name INTO temp_var_name
  FROM Employee
  WHERE emp_id = p_id;

  IF p_salary > 0 THEN

    UPDATE Employee
    SET emp_salary = p_salary
    WHERE emp_id = p_id;

    p_message := 'SALARY UPDATED SUCCESSFULLY';

  ELSE

    p_message := 'INVALID SALARY';

  END IF;

  EXCEPTION
    WHEN NO_DATA_FOUND THEN
      p_message := 'EMPLOYEE NOT FOUND';

END;
/

DECLARE
  v_message VARCHAR2(100);
BEGIN
  UpdateSalary(1, 60000, v_message);
  DBMS_OUTPUT.PUT_LINE(v_message);
END;
/

SELECT * FROM Employee;

