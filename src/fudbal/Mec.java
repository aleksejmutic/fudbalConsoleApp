package fudbal;

import java.util.Date;

public class Mec {
    private int mecId;
    private int domacinId;
    private int gostId;
    private Date datum;
    private String rezultat;
    private String tipUtakmice;
    private String mjestoOdigravanja;

    public Mec(int mecId, int domacinId, int gostId, Date datum, String rezultat, String tipUtakmice, String mjestoOdigravanja) {
        this.mecId = mecId;
        this.domacinId = domacinId;
        this.gostId = gostId;
        this.datum = datum;
        this.rezultat = rezultat;
        this.tipUtakmice = tipUtakmice;
        this.mjestoOdigravanja = mjestoOdigravanja;
    }

    // Konstruktor bez ID-a, posto njega samog dodaje baza podataka, auto increment
    public Mec(int domacinId, int gostId, Date datum, String rezultat, String tipUtakmice, String mjestoOdigravanja) {
        this.domacinId = domacinId;
        this.gostId = gostId;
        this.datum = datum;
        this.rezultat = rezultat;
        this.tipUtakmice = tipUtakmice;
        this.mjestoOdigravanja = mjestoOdigravanja;
    }

    public int getMecId() {
        return mecId;
    }

    public void setMecId(int mecId) {
        this.mecId = mecId;
    }

    public int getDomacinId() {
        return domacinId;
    }

    public void setDomacinId(int domacinId) {
        this.domacinId = domacinId;
    }

    public int getGostId() {
        return gostId;
    }

    public void setGostId(int gostId) {
        this.gostId = gostId;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    public String getRezultat() {
        return rezultat;
    }

    public void setRezultat(String rezultat) {
        this.rezultat = rezultat;
    }

    public String getTipUtakmice() {
        return tipUtakmice;
    }

    public void setTipUtakmice(String tipUtakmice) {
        this.tipUtakmice = tipUtakmice;
    }

    public String getMjestoOdigravanja() {
        return mjestoOdigravanja;
    }

    public void setMjestoOdigravanja(String mjestoOdigravanja) {
        this.mjestoOdigravanja = mjestoOdigravanja;
    }

    @Override
    public String toString() {
        return  "mecId:" + mecId +
                ", domacinId:" + domacinId +
                ", gostId:" + gostId +
                ", datum:" + datum +
                ", rezultat:'" + rezultat + '\'' +
                ", tipUtakmice:'" + tipUtakmice + '\'' +
                ", mjestoOdigravanja:'" + mjestoOdigravanja + '\''; 
    }
}
