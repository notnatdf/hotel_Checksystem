-- Migration script to add cleaning_status column to guest_list table
-- Run this script in your MariaDB client to fix the database schema

ALTER TABLE guest_list 
ADD COLUMN cleaning_status VARCHAR(20) DEFAULT 'CLEAN';

-- Update existing records to have CLEAN status for STAYING guests
UPDATE guest_list 
SET cleaning_status = 'CLEAN' 
WHERE status = 'STAYING' AND cleaning_status IS NULL;

-- Update existing records to have DIRTY status for CHECKED_OUT guests
UPDATE guest_list 
SET cleaning_status = 'DIRTY' 
WHERE status = 'CHECKED_OUT' AND cleaning_status IS NULL;
