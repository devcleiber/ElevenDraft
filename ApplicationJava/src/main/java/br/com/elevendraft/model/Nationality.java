package main.java.br.com.elevendraft.model;
public class Nationality {
    private int NationalityID;
    private String Name;

//Constructors:
    public Nationality(int nationalityID, String name) {
        setNationalityID(nationalityID);
        setName(name);
    }

// Getters and setters:
    public int getNationalityID() {
        return NationalityID;
    }

    public void setNationalityID(int nationalityID) {
        NationalityID = nationalityID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }
}
