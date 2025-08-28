package entities;

public class Quadro extends Item{

    private String stile;

    public Quadro(){
    }

    public Quadro(String title, String author, Integer yearPublication, String stile) {
        super(title, author, yearPublication);
        this.stile = stile;
    }

    public String getStile() {
        return stile;
    }

    public void setStile(String stile) {
        this.stile = stile;
    }

    @Override
    public String toString(){
        return super.toString() + "-> Stile: " + stile;
    }
}
