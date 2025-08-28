package entities;

public class Revista extends Item{

    private static final double MULTA_ATRASO = 0.25;
    private Integer edition;
    private String publicationDate;

    public Revista(){
    }

    public Revista(String title, String author, Integer yearPublication, Integer edition, String publicationDate) {
        super(title, author, yearPublication);
        this.edition = edition;
        this.publicationDate = publicationDate;
    }

    public Integer getEdition() {
        return edition;
    }

    public void setEdition(Integer edition) {
        this.edition = edition;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }

    @Override
    public double lateFine(int delayDays) {
        return delayDays * MULTA_ATRASO;
    }

    @Override
    public String toString(){
        return super.toString() + "-> Edition: " + edition + "\n-> Date of publication: " + publicationDate;
    }
}
