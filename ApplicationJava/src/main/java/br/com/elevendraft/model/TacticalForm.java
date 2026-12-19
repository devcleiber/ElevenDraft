package main.java.br.com.elevendraft.model;

public class TacticalForm {
    private int TacticalFormId;
    private String name;
    private String description;

    public TacticalForm(int tacticalFormId, String name, String description) {
        setTacticalFormId(tacticalFormId);
        setName(name);
        setDescription(description);
    }

    //getters and setters
    public int getTacticalFormId() {
        return TacticalFormId;
    }

    public void setTacticalFormId(int tacticalFormId) {
        TacticalFormId = tacticalFormId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            System.out.println("Description cannot be empty");
            return;
        }
        this.description = description;
    }
}
