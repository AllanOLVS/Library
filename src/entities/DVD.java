package entities;

public class DVD extends Item{

    private static final double MULTA_ATRASO = 1.0;
    private String gender;
    private Integer duration;

    public DVD(){
    }

    public DVD(String title, String author, Integer yearPublication, String gender, Integer duration) {
        super(title, author, yearPublication);
        this.gender = gender;
        this.duration = duration;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    @Override
    public double lateFine(int delayDays) {
        return delayDays * MULTA_ATRASO;
    }

    @Override
    public String toString(){
        return super.toString() + "-> Gender: " + gender + "\n-> Duration in minuts: " + duration;
    }
}
