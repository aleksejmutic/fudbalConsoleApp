package fudbal;

public class Tim {
    private int timId;
    private String naziv;
    private String grad;
    private int godinaOsnivanja;
    private String stadion;

    public Tim(int timId, String naziv, String grad, int godinaOsnivanja, String stadion) {
        this.timId = timId;
        this.naziv = naziv;
        this.grad = grad;
        this.godinaOsnivanja = godinaOsnivanja;
        this.stadion = stadion;
    }

    // Konstruktor bez ID-a, posto njega samog dodaje baza podataka, auto increment
    public Tim(String naziv, String grad, int godinaOsnivanja, String stadion) {
        this.naziv = naziv;
        this.grad = grad;
        this.godinaOsnivanja = godinaOsnivanja;
        this.stadion = stadion;
    }

    public int getTimId() {
        return timId;
    }

    public void setTimId(int timId) {
        this.timId = timId;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getGrad() {
        return grad;
    }

    public void setGrad(String grad) {
        this.grad = grad;
    }

    public int getGodinaOsnivanja() {
        return godinaOsnivanja;
    }

    public void setGodinaOsnivanja(int godinaOsnivanja) {
        this.godinaOsnivanja = godinaOsnivanja;
    }

    public String getStadion() {
        return stadion;
    }

    public void setStadion(String stadion) {
        this.stadion = stadion;
    }

    @Override
    public String toString() {
        return  "timId:" + timId +
                ", naziv:'" + naziv + '\'' +
                ", grad:'" + grad + '\'' +
                ", godinaOsnivanja:" + godinaOsnivanja +
                ", stadion:'" + stadion + '\'';
    }
}
