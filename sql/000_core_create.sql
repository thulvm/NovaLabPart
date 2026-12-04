-- Core database of the Nova LAB platform. Owned by the core team.
USE master
GO
IF DB_ID('NovaLabPlatform') IS NOT NULL
BEGIN
    ALTER DATABASE NovaLabPlatform SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE NovaLabPlatform;
END
GO
CREATE DATABASE NovaLabPlatform
GO
USE NovaLabPlatform
GO
CREATE TABLE CORE_Users (
    userId varchar(20) NOT NULL PRIMARY KEY,
    password varchar(50) NOT NULL,
    fullName nvarchar(100) NOT NULL,
    role varchar(20) NOT NULL,
    major varchar(20) NULL,
    active bit NOT NULL DEFAULT 1
);
CREATE TABLE CORE_Projects (
    projectId varchar(10) NOT NULL PRIMARY KEY,
    title nvarchar(150) NOT NULL,
    leaderId varchar(20) NOT NULL REFERENCES CORE_Users(userId)
);
CREATE TABLE CORE_ProjectMembers (
    projectId varchar(10) NOT NULL REFERENCES CORE_Projects(projectId),
    userId varchar(20) NOT NULL REFERENCES CORE_Users(userId),
    PRIMARY KEY (projectId, userId)
);
GO
INSERT INTO CORE_Users VALUES ('admin', '123', N'Lab Manager', 'Admin', NULL, 1);
INSERT INTO CORE_Users VALUES ('lec01', '123', N'Lecturer One', 'Lecturer', NULL, 1);
INSERT INTO CORE_Users VALUES ('ta01', '123', N'Teaching Assistant One', 'TA', NULL, 1);
INSERT INTO CORE_Users VALUES ('s01', '123', N'Student 01', 'Student', 'AI', 1);
INSERT INTO CORE_Users VALUES ('s02', '123', N'Student 02', 'Student', 'SE', 1);
INSERT INTO CORE_Users VALUES ('s05', '123', N'Student 05', 'Student', 'IC', 1);
INSERT INTO CORE_Projects VALUES ('P01', N'Energy monitoring', 's01');
INSERT INTO CORE_Projects VALUES ('P02', N'Edge camera', 's05');
INSERT INTO CORE_ProjectMembers VALUES ('P01', 's01');
INSERT INTO CORE_ProjectMembers VALUES ('P01', 's02');
INSERT INTO CORE_ProjectMembers VALUES ('P02', 's05');
GO
