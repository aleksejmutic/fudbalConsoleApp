package fudbal.dao;

import fudbal.Igrac;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IgracDAO {

    private final Connection conn;

    public IgracDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Igrac> getAll() throws SQLException {
        List<Igrac> igraci = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM igraci")) {

            while (rs.next()) {
                Igrac igrac = new Igrac(
                    rs.getInt("igrac_id"),
                    rs.getString("ime"),
                    rs.getString("prezime"),
                    rs.getString("pozicija"),
                    rs.getInt("tim_id"),
                    rs.getInt("broj_golova")
                );
                igraci.add(igrac);
            }
        }
        return igraci;
    }

    public void create(Igrac igrac) throws SQLException {
        String sql = "INSERT INTO igraci (ime, prezime, pozicija, tim_id, broj_golova) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, igrac.getIme());
            ps.setString(2, igrac.getPrezime());
            ps.setString(3, igrac.getPozicija());
            ps.setInt(4, igrac.getTimId());
            ps.setInt(5, igrac.getBrojGolova());
            ps.executeUpdate();
        }
    }

    public void update(Igrac igrac) throws SQLException {
        String sql = "UPDATE igraci SET ime=?, prezime=?, pozicija=?, tim_id=?, broj_golova=? WHERE igrac_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, igrac.getIme());
            ps.setString(2, igrac.getPrezime());
            ps.setString(3, igrac.getPozicija());
            ps.setInt(4, igrac.getTimId());
            ps.setInt(5, igrac.getBrojGolova());
            ps.setInt(6, igrac.getIgracId());
            ps.executeUpdate();
        }
    }

    public void delete(int igracId) throws SQLException {
        String sql = "DELETE FROM igraci WHERE igrac_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, igracId);
            ps.executeUpdate();
        }
    }
    
    public Igrac getById(int id) throws SQLException {
        String sql = "SELECT * FROM igraci WHERE igrac_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Igrac(
                        rs.getInt("igrac_id"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("pozicija"),
                        rs.getInt("tim_id"),
                        rs.getInt("broj_golova")
                    );
                }
                return null;
            }
        }
    }

}
