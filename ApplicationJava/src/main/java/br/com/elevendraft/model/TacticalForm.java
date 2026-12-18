package main.java.br.com.elevendraft.model;

public class TacticalForm {
    private int TacticalFormId;
    private String Name;
    private String Description;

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
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }
}
