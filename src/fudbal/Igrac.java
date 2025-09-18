package fudbal;

public class Igrac {
    private int igracId;
    private String ime;
    private String prezime;
    private String pozicija;
    private int timId;
    private int brojGolova;

    public Igrac(int igracId, String ime, String prezime, String pozicija, int timId, int brojGolova) {
        this.igracId = igracId;
        this.ime = ime;
        this.prezime = prezime;
        this.pozicija = pozicija;
        this.timId = timId;
        this.brojGolova = brojGolova;
    }

    // Konstruktor bez ID-a, posto njega samog dodaje baza podataka, auto increment
    public Igrac(String ime, String prezime, String pozicija, int timId, int brojGolova) {
        this.ime = ime;
        this.prezime = prezime;
        this.pozicija = pozicija;
        this.timId = timId;
        this.brojGolova = brojGolova;
    }

    public int getIgracId() {
        return igracId;
    }

    public void setIgracId(int igracId) {
        this.igracId = igracId;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getPozicija() {
        return pozicija;
    }

    public void setPozicija(String pozicija) {
        this.pozicija = pozicija;
    }

    public int getTimId() {
        return timId;
    }

    public void setTimId(int timId) {
        this.timId = timId;
    }

    public int getBrojGolova() {
        return brojGolova;
    }

    public void setBrojGolova(int brojGolova) {
        this.brojGolova = brojGolova;
    }

    @Override
    public String toString() {
        return  "igracId:" + igracId +
                ", ime:'" + ime + '\'' +
                ", prezime:'" + prezime + '\'' +
                ", pozicija:'" + pozicija + '\'' +
                ", timId:" + timId +
                ", brojGolova:" + brojGolova;
    }
}
