INSERT INTO Category VALUES (1, 'Computer Science');

UPDATE Book
SET title = 'DBMS Concepts'
WHERE book_id = 1;

DELETE FROM Issue
WHERE return_date IS NOT NULL;

LOAD DATA INFILE 'books.csv'
INTO TABLE Book
FIELDS TERMINATED BY ','
LINES TERMINATED BY '\n';