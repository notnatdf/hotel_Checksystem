# Database Migration Instructions

## How to Run the Migration

Since the MariaDB command-line tools are not available in your PATH, please run the migration manually:

### Option 1: Using HeidiSQL or MySQL Workbench
1. Open your database client (HeidiSQL, MySQL Workbench, or similar)
2. Connect to your `guest_list` database
3. Open the file `src/main/resources/schema.sql`
4. Execute the SQL statements

### Option 2: Copy and Paste
1. Open your database client
2. Connect to the `guest_list` database
3. Copy and paste this SQL:

```sql
ALTER TABLE guest_list 
ADD COLUMN cleaning_status VARCHAR(20) DEFAULT 'CLEAN';

UPDATE guest_list 
SET cleaning_status = 'CLEAN' 
WHERE status = 'STAYING' AND cleaning_status IS NULL;

UPDATE guest_list 
SET cleaning_status = 'DIRTY' 
WHERE status = 'CHECKED_OUT' AND cleaning_status IS NULL;
```

4. Execute the SQL

### After Running the Migration
Restart your Spring Boot application and test guest registration. The error should be resolved.
