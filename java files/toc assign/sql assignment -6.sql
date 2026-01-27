use librarydb;


CREATE USER 'lib_user' IDENTIFIED BY 'password123';

GRANT SELECT, INSERT ON LibraryDB.* TO 'lib_user';

REVOKE INSERT ON LibraryDB.* FROM 'lib_user';

DROP USER 'lib_user';