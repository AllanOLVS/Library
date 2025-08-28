package entities;

public class Livro extends Item{

    private static final double MULTA_ATRASO = 0.50;
    private Integer isbm;
    private Integer numberPages;

    public Livro(){
    }

    public Livro(String title, String author, Integer yearPublication, Integer isbm, Integer numberPages){
        super(title, author, yearPublication);
        this.isbm = isbm;
        this.numberPages = numberPages;
    }

    public Integer getIsbm() {
        return isbm;
    }

    public void setIsbm(Integer isbm) {
        this.isbm = isbm;
    }

    public Integer getNumberPages() {
        return numberPages;
    }

    public void setNumberPages(Integer numberPages) {
        this.numberPages = numberPages;
    }

    @Override
    public double lateFine(int delayDays) {
        return delayDays * MULTA_ATRASO;
    }
    
    @Override
    public String toString(){
        return super.toString() + "-> ISBM: " + isbm + "\n-> Number of Pages: " + numberPages;
    }
}
