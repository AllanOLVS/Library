package entities;

public abstract class Item {

    protected String title;
    protected String author;
    protected Integer yearPublication;

    public Item(){
    }

    public Item(String title, String author, Integer yearPublication){
        this.title = title;
        this.author = author;
        this.yearPublication = yearPublication;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getYearPublication() {
        return yearPublication;
    }

    public void setYearPublication(Integer yearPublication) {
        this.yearPublication = yearPublication;
    }

    // Calcular multa por atraso
    public abstract double lateFine(int delayDay);

    public String toString(){
        return "-> Title: "+title+"\n-> Author: "+author+"\n-> Year of publication: "+yearPublication +"\n";
    }

}
