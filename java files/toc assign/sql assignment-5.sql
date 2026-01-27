use librarydb;

CREATE INDEX idx_book_title ON Book(title);

DROP INDEX idx_book_title ON Book;