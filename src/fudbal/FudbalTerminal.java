package fudbal;

import fudbal.dao.TimDAO;
import fudbal.dao.IgracDAO;
import fudbal.dao.MecDAO;

import java.sql.Connection;
import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class FudbalTerminal {

    private final Scanner s = new Scanner(System.in);

    public void start() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            TimDAO timDAO = new TimDAO(conn);
            IgracDAO igracDAO = new IgracDAO(conn);
            MecDAO mecDAO = new MecDAO(conn);

            while (true) {
                printMenu();

                int opcija;
                while (true) {
                    opcija = readInt("Izaberite opciju: ");
                    if (opcija >= 0 && opcija <= 12) break;
                    System.out.println("Nepoznata opcija, pokusajte ponovo.");
                }

                switch (opcija) {
                    case 1 -> prikaziSveTimove(timDAO);
                    case 2 -> dodajNoviTim(timDAO);
                    case 3 -> izmeniTim(timDAO);
                    case 4 -> obrisiTim(timDAO);
                    case 5 -> prikaziSveIgrace(igracDAO);
                    case 6 -> dodajIgraca(igracDAO);
                    case 7 -> izmeniIgraca(igracDAO);
                    case 8 -> obrisiIgraca(igracDAO);
                    case 9 -> prikaziSveMeceve(mecDAO);
                    case 10 -> dodajMec(mecDAO);
                    case 11 -> izmeniMec(mecDAO);
                    case 12 -> obrisiMec(mecDAO);
                    case 0 -> {
                        System.out.println("Izlaz iz programa.");
                        return;
                    }
                }
            }

        } catch (Exception e) {
            System.err.println("Greška prilikom rada sa bazom podataka:");
            e.printStackTrace();
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (s.hasNextInt()) {
                int val = s.nextInt();
                s.nextLine(); 
                return val;
            } else {
                System.out.println("Molim unesite validan ceo broj.");
                s.nextLine(); 
            }
        }
    }

    private void printMenu() {
        System.out.println("_________________________________________");
        System.out.println("___________________Aplikacija za praćenje fudbalskih utakmica______________________");
        System.out.println("_________________________________________");
        System.out.println("1. Prikaz svih timova");
        System.out.println("2. Dodaj novi tim");
        System.out.println("3. Izmeni podatke tima");
        System.out.println("4. Obrisi tim");
        System.out.println("5. Prikaz svih igraca");
        System.out.println("6. Dodaj igraca");
        System.out.println("7. Izmeni podatke igraca");
        System.out.println("8. Obrisi igraca");
        System.out.println("9. Prikaz svih meceva");
        System.out.println("10. Dodaj mec");
        System.out.println("11. Izmeni podatke meca");
        System.out.println("12. Obrisi mec");
        System.out.println("0. Izlaz");
        System.out.println("_________________________________________");
    }

    // ------------------ TIM ------------------

    private void prikaziSveTimove(TimDAO dao) throws Exception {
        List<Tim> timovi = dao.getAll();
        timovi.forEach(System.out::println);
    }

    private void dodajNoviTim(TimDAO dao) throws Exception {
        System.out.print("Naziv tima: ");
        String naziv = s.nextLine();
        System.out.print("Grad: ");
        String grad = s.nextLine();
        int godina = readInt("Godina osnivanja: ");
        System.out.print("Stadion: ");
        String stadion = s.nextLine();

        Tim tim = new Tim(naziv, grad, godina, stadion);
        dao.create(tim);
        System.out.println("Tim dodat.");
    }

    private void izmeniTim(TimDAO dao) throws Exception {
        Tim tim;
        int id;
        while (true) {
            id = readInt("ID tima za izmenu: ");
            tim = dao.getById(id);
            if (tim != null) break;
            System.out.println("Tim sa ID " + id + " ne postoji.");
        }

        System.out.print("Novi naziv (" + tim.getNaziv() + "): ");
        String naziv = s.nextLine();
        if (naziv.isEmpty()) naziv = tim.getNaziv();

        System.out.print("Novi grad (" + tim.getGrad() + "): ");
        String grad = s.nextLine();
        if (grad.isEmpty()) grad = tim.getGrad();

        int godina;
        while (true) {
            System.out.print("Nova godina osnivanja (" + tim.getGodinaOsnivanja() + "): ");
            String str = s.nextLine();
            if (str.isEmpty()) {
                godina = tim.getGodinaOsnivanja();
                break;
            }
            try {
                godina = Integer.parseInt(str);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Neispravan unos.");
            }
        }

        System.out.print("Novi stadion (" + tim.getStadion() + "): ");
        String stadion = s.nextLine();
        if (stadion.isEmpty()) stadion = tim.getStadion();

        Tim novi = new Tim(id, naziv, grad, godina, stadion);
        dao.update(novi);
        System.out.println("Tim izmenjen.");
    }

    private void obrisiTim(TimDAO dao) throws Exception {
        int id = readInt("ID tima za brisanje: ");
        Tim existing = dao.getById(id);
        if (existing == null) {
            System.out.println("Tim ne postoji.");
            return;
        }
        dao.delete(id);
        System.out.println("Tim obrisan.");
    }

    // ------------------ IGRAC ------------------

    private void prikaziSveIgrace(IgracDAO dao) throws Exception {
        List<Igrac> igraci = dao.getAll();
        igraci.forEach(System.out::println);
    }

    private void dodajIgraca(IgracDAO dao) throws Exception {
        System.out.print("Ime: ");
        String ime = s.nextLine();
        System.out.print("Prezime: ");
        String prezime = s.nextLine();
        System.out.print("Pozicija: ");
        String pozicija = s.nextLine();
        int timId = readInt("ID tima: ");
        int golovi = readInt("Broj golova: ");

        Igrac igrac = new Igrac(ime, prezime, pozicija, timId, golovi);
        dao.create(igrac);
        System.out.println("Igrac dodat.");
    }

    private void izmeniIgraca(IgracDAO dao) throws Exception {
        int id = readInt("ID igraca: ");
        Igrac existing = dao.getById(id);
        if (existing == null) {
            System.out.println("Igrac ne postoji.");
            return;
        }

        System.out.print("Novo ime: ");
        String ime = s.nextLine();
        System.out.print("Novo prezime: ");
        String prezime = s.nextLine();
        System.out.print("Nova pozicija: ");
        String pozicija = s.nextLine();
        int timId = readInt("Novi tim ID: ");
        int golovi = readInt("Broj golova: ");

        Igrac igrac = new Igrac(id, ime, prezime, pozicija, timId, golovi);
        dao.update(igrac);
        System.out.println("Igrac izmenjen.");
    }

    private void obrisiIgraca(IgracDAO dao) throws Exception {
        int id = readInt("ID igraca: ");
        Igrac existing = dao.getById(id);
        if (existing == null) {
            System.out.println("Igrac ne postoji.");
            return;
        }
        dao.delete(id);
        System.out.println("Igrac obrisan.");
    }

    // ------------------ MEC ------------------

    private void prikaziSveMeceve(MecDAO dao) throws Exception {
        List<Mec> mecevi = dao.getAll();
        mecevi.forEach(System.out::println);
    }

    private Date readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = s.nextLine();
            try {
                return Date.valueOf(input);
            } catch (Exception e) {
                System.out.println("Nepravilan format. Ocekivano: yyyy-mm-dd");
            }
        }
    }

    private void dodajMec(MecDAO dao) throws Exception {
        int domacin = readInt("ID domacina: ");
        int gost = readInt("ID gosta: ");
        Date datum = readDate("Datum (yyyy-mm-dd): ");
        System.out.print("Rezultat: ");
        String rezultat = s.nextLine();
        String tip = readTipUtakmice();
        System.out.print("Mjesto odigravanja: ");
        String mjesto = s.nextLine();

        Mec mec = new Mec(domacin, gost, datum, rezultat, tip, mjesto);
        dao.create(mec);
        System.out.println("Mec dodat.");
    }

    private void izmeniMec(MecDAO dao) throws Exception {
        int id;
        Mec mec;
        while (true) {
            id = readInt("ID meca: ");
            mec = dao.getById(id);
            if (mec != null) break;
            System.out.println("Mec ne postoji.");
        }

        int domacin = readInt("Novi domacin ID: ");
        int gost = readInt("Novi gost ID: ");
        Date datum = readDate("Novi datum (yyyy-mm-dd): ");
        System.out.print("Novi rezultat: ");
        String rezultat = s.nextLine();
        String tip = readTipUtakmice();
        System.out.print("Novo mjesto: ");
        String mjesto = s.nextLine();

        Mec novi = new Mec(id, domacin, gost, datum, rezultat, tip, mjesto);
        dao.update(novi);
        System.out.println("Mec izmenjen.");
    }

    private void obrisiMec(MecDAO dao) throws Exception {
        int id = readInt("ID meca: ");
        Mec mec = dao.getById(id);
        if (mec == null) {
            System.out.println("Mec ne postoji.");
            return;
        }
        dao.delete(id);
        System.out.println("Mec obrisan.");
    }

    private String readTipUtakmice() {
        while (true) {
            System.out.println("Tip utakmice:");
            System.out.println("1. kolo");
            System.out.println("2. kup");
            System.out.print("Izaberite opciju (1 ili 2): ");
            String input = s.nextLine().trim();
            if (input.equals("1")) return "kolo";
            if (input.equals("2")) return "kup";
            System.out.println("Nepoznata opcija.");
        }
    }
}
