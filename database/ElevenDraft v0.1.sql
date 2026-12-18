-- CREATE DATABASE ElevenDraft and USE ElevenDraft;
USE ElevenDraft;
-- CREATE A TABLES 
CREATE TABLE Nationality(
    NationalityID INT NOT NULL AUTO_INCREMENT,
    Name VARCHAR(50) NOT NULL,
    PRIMARY KEY (NationalityID)
);
CREATE TABLE TacticalForms (
    TacticalFormID INT NOT NULL AUTO_INCREMENT,
    Name VARCHAR(50) NOT NULL,
    Description VARCHAR(255) NOT NULL,
    PRIMARY KEY (TacticalFormID)
);
CREATE TABLE Divisions (
    DivisionID INT NOT NULL AUTO_INCREMENT,
    Name VARCHAR(90) NOT NULL UNIQUE,
    PRIMARY KEY (DivisionID)
);
CREATE TABLE Clubs (
    ClubID INT NOT NULL AUTO_INCREMENT,
    Name VARCHAR(100) NOT NULL UNIQUE,
    NationalityID INT,
    TacticalFormID INT,
    PRIMARY KEY (ClubID),
    FOREIGN KEY (NationalityID) REFERENCES Nationality(NationalityID),
    FOREIGN KEY (TacticalFormID) REFERENCES TacticalForms(TacticalFormID),
);
CREATE TABLE Players(
    PlayerID INT NOT NULL AUTO_INCREMENT,
    Name VARCHAR(100) NOT NULL,
    DateOfBirth DATE NOT NULL,
    Rate INT CHECK (
        Rate BETWEEN 1 AND 100
    ) NOT NULL,
    Pass INT CHECK (
        Pass BETWEEN 1 AND 100
    ) NOT NULL,
    Shoot INT CHECK (
        Shoot BETWEEN 1 AND 100
    ) NOT NULL,
    Dribble INT CHECK (
        Dribble BETWEEN 1 AND 100
    ) NOT NULL,
    Defense INT CHECK (
        Defense BETWEEN 1 AND 100
    ) NOT NULL,
    Physical INT CHECK (
        Physical BETWEEN 1 AND 100
    ) NOT NULL,
    Overall INT GENERATED ALWAYS AS (
        ROUND(
            (
                Rate + Pass + Shoot + Dribble + Defense + Physical
            ) / 6
        )
    ) STORED,
    NationalityID INT NOT NULL,
    ClubID INT NOT NULL,
    PRIMARY KEY (PlayerID),
    FOREIGN KEY (NationalityID) REFERENCES Nationality(NationalityID),
    FOREIGN KEY (ClubID) REFERENCES Clubs(ClubID)
);
CREATE TABLE Selections(
    SelectionID INT NOT NULL AUTO_INCREMENT,
    Name VARCHAR(100) NOT NULL UNIQUE,
    NationalityID INT NOT NULL UNIQUE,
    TacticalFormID INT NOT NULL,
    PRIMARY KEY (SelectionID),
    FOREIGN KEY (NationalityID) REFERENCES Nationality(NationalityID),
    FOREIGN KEY (TacticalFormID) REFERENCES TacticalForms(TacticalFormID),
    -- Calculate the average of the overall of all players in the selection
);
-- ALTER TABLE CLubs:
ALTER TABLE Clubs
ADD DivisionID INT,
    ADD FOREIGN KEY (DivisionID) REFERENCES Divisions(DivisionID);