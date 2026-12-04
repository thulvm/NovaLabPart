-- Part EX: tables start with EX_ only.
USE NovaLabPlatform
GO
CREATE TABLE EX_Notes (
    noteId int IDENTITY(1,1) NOT NULL PRIMARY KEY,
    projectId varchar(10) NOT NULL,
    userId varchar(20) NOT NULL,
    content nvarchar(200) NOT NULL,
    createdAt datetime NOT NULL,
    updatedAt datetime NULL
);
GO
