package main.java.br.com.elevendraft.model;
public class Club {
    private int clubId;
    private String name;
    private Nationality nationality;
    private TacticalForm tacticalForm;
    private Division division;

    public Club(int clubId, String name, Nationality nationality, TacticalForm tacticalForm, Division division) {
        this.clubId = clubId;
        setName(name);
        setNationality(nationality);
        setTacticalForm(tacticalForm);
        setDivision(division);
    }

//getters and setters:

    public int getClubId() {
        return clubId;
    }

    public void setClubId(int clubId) {
        this.clubId = clubId;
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

    public Nationality getNationality() {
        return nationality;
    }

    public void setNationality(Nationality nationality) {
        if (nationality == null){
            System.out.println("Nationality cannot be empty");
            return;
        }
        this.nationality = nationality;
    }

    public TacticalForm getTacticalForm() {
        return tacticalForm;
    }

    public void setTacticalForm(TacticalForm tacticalForm) {
        if (tacticalForm == null) {
            System.out.println("Tactical Form cannot be empty");
            return;
        }
        this.tacticalForm = tacticalForm;
    }

    public Division getDivision() {
        return division;
    }

    public void setDivision(Division division) {
        if (division == null) {
            System.out.println("Division cannot be empty");
            return;
        }
        this.division = division;
    }
}
