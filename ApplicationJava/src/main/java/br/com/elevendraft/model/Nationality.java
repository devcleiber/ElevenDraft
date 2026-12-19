package main.java.br.com.elevendraft.model;
public class Nationality {
    private int nationalityID;
    private String name;

//Constructors:
    public Nationality(int nationalityID, String name) {
        setNationalityID(nationalityID);
        setName(name);
    }

// Getters and setters:
    public int getNationalityID() {
        return nationalityID;
    }

    public void setNationalityID(int nationalityID) {
        // momentaneamente vazio
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Name cannot be empty");
            return;
        }
        this.name = name;
    }
}
