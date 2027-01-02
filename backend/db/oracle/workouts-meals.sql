-- Run as the project schema in the Oracle Free PDB.
-- Creates missing objects only. Existing objects and rows are left unchanged.
-- Oracle DDL commits implicitly. Review the target connection before running.

DECLARE
  object_count NUMBER;
BEGIN
  SELECT COUNT(*) INTO object_count FROM user_sequences WHERE sequence_name = 'WORKOUT_SEQ';
  IF object_count = 0 THEN
    EXECUTE IMMEDIATE 'CREATE SEQUENCE WORKOUT_SEQ START WITH 1 INCREMENT BY 1';
  END IF;

  SELECT COUNT(*) INTO object_count FROM user_sequences WHERE sequence_name = 'MEAL_SEQ';
  IF object_count = 0 THEN
    EXECUTE IMMEDIATE 'CREATE SEQUENCE MEAL_SEQ START WITH 1 INCREMENT BY 1';
  END IF;
END;
/

DECLARE
  object_count NUMBER;
BEGIN
  SELECT COUNT(*) INTO object_count FROM user_tables WHERE table_name = 'WORKOUTS';
  IF object_count = 0 THEN
    EXECUTE IMMEDIATE q'[
      CREATE TABLE WORKOUTS (
        ID NUMBER(19) PRIMARY KEY,
        WORKOUT_NAME VARCHAR2(120 CHAR) NOT NULL,
        WORKOUT_TYPE VARCHAR2(40 CHAR) NOT NULL,
        DURATION_MINUTES NUMBER(10) NOT NULL,
        CALORIES_BURNED NUMBER(10) NOT NULL,
        WORKOUT_DATE DATE NOT NULL,
        NOTES VARCHAR2(1000 CHAR),
        USER_ID NUMBER(19) NOT NULL,
        CONSTRAINT FK_WORKOUTS_USER FOREIGN KEY (USER_ID) REFERENCES APP_USERS(ID)
      )
    ]';
  END IF;

  SELECT COUNT(*) INTO object_count FROM user_tables WHERE table_name = 'MEALS';
  IF object_count = 0 THEN
    EXECUTE IMMEDIATE q'[
      CREATE TABLE MEALS (
        ID NUMBER(19) PRIMARY KEY,
        MEAL_NAME VARCHAR2(120 CHAR) NOT NULL,
        MEAL_TYPE VARCHAR2(20 CHAR) NOT NULL,
        CALORIES NUMBER(10) NOT NULL,
        PROTEIN NUMBER(10,2) NOT NULL,
        CARBOHYDRATES NUMBER(10,2) NOT NULL,
        FATS NUMBER(10,2) NOT NULL,
        MEAL_DATE DATE NOT NULL,
        NOTES VARCHAR2(1000 CHAR),
        USER_ID NUMBER(19) NOT NULL,
        CONSTRAINT FK_MEALS_USER FOREIGN KEY (USER_ID) REFERENCES APP_USERS(ID)
      )
    ]';
  END IF;
END;
/
