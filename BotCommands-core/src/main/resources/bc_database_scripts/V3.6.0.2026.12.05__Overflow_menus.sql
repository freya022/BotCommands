------------------------------------------------------ 11th migration script for BotCommands -----------------------------------------------------
---------------------------------- Make sure to run the previous scripts (chronological order) before this one -----------------------------------

SET SCHEMA 'bc';

UPDATE bc_version
SET version = '3.6.0'
WHERE one_row = true;

ALTER TABLE bc_component
    DROP CONSTRAINT IF EXISTS bc_component_component_type_check;

ALTER TABLE bc_component
    DROP CONSTRAINT IF EXISTS "CONSTRAINT_DA";
