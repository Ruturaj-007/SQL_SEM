
-- TOPIC 10: STRING MANIPULATION FUNCTIONS
-- Extract First, Middle and Last Name


-- STEP 1: Create Person table

CREATE TABLE Person (
    FullName VARCHAR2(100)
);


-- STEP 2: Create NameParts table

CREATE TABLE NameParts (
    FirstName VARCHAR2(30),
    MiddleName VARCHAR2(30),
    LastName VARCHAR2(30)
);


-- STEP 3: Insert full name

INSERT INTO Person
VALUES ('John Middle Smith');


-- STEP 4: Separate the name and insert into NameParts

INSERT INTO NameParts
SELECT
    REGEXP_SUBSTR(FullName, '[^ ]+', 1, 1),
    REGEXP_SUBSTR(FullName, '[^ ]+', 1, 2),
    REGEXP_SUBSTR(FullName, '[^ ]+', 1, 3)
FROM Person;


-- STEP 5: Display the separated name

SELECT * FROM NameParts;


-- STEP 6: Display original full name

SELECT * FROM Person;
