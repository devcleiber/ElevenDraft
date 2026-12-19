package main.java.br.com.elevendraft.model;

public class Division {
    private int divisionId;
    private String name;
    public Division(int divisionId, String name) {
        this.divisionId = divisionId;
        this.name = name;
    }
//getters and setters:

    public int getDivisionId() {
        return divisionId;
    }

    public void setDivisionId(int divisionId) {
        this.divisionId = divisionId;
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
