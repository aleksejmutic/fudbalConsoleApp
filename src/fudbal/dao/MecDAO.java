package fudbal.dao;

import fudbal.Mec;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MecDAO {

    private final Connection conn;

    public MecDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Mec> getAll() throws SQLException {
        List<Mec> mecevi = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM mecevi")) {

            while (rs.next()) {
                Mec mec = new Mec(
                    rs.getInt("mec_id"),
                    rs.getInt("domacin_id"),
                    rs.getInt("gost_id"),
                    rs.getDate("datum"),
                    rs.getString("rezultat"),
                    rs.getString("tip_utakmice"),
                    rs.getString("mjesto_odigravanja")
                );
                mecevi.add(mec);
            }
        }
        return mecevi;
    }

    public void create(Mec mec) throws SQLException {
        String sql = "INSERT INTO mecevi (domacin_id, gost_id, datum, rezultat, tip_utakmice, mjesto_odigravanja) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, mec.getDomacinId());
            ps.setInt(2, mec.getGostId());
            ps.setDate(3, new java.sql.Date(mec.getDatum().getTime()));
            ps.setString(4, mec.getRezultat());
            ps.setString(5, mec.getTipUtakmice());
            ps.setString(6, mec.getMjestoOdigravanja());
            ps.executeUpdate();
        }
    }

    public void update(Mec mec) throws SQLException {
        String sql = "UPDATE mecevi SET domacin_id=?, gost_id=?, datum=?, rezultat=?, tip_utakmice=?, mjesto_odigravanja=? WHERE mec_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, mec.getDomacinId());
            ps.setInt(2, mec.getGostId());
            ps.setDate(3, new java.sql.Date(mec.getDatum().getTime()));
            ps.setString(4, mec.getRezultat());
            ps.setString(5, mec.getTipUtakmice());
            ps.setString(6, mec.getMjestoOdigravanja());
            ps.setInt(7, mec.getMecId());
            ps.executeUpdate();
        }
    }

    public void delete(int mecId) throws SQLException {
        String sql = "DELETE FROM mecevi WHERE mec_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, mecId);
            ps.executeUpdate();
        }
    }
    
    public Mec getById(int id) throws SQLException {
        String sql = "SELECT * FROM mecevi WHERE mec_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Mec(
                        rs.getInt("mec_id"),
                        rs.getInt("domacin_id"),
                        rs.getInt("gost_id"),
                        rs.getDate("datum"),
                        rs.getString("rezultat"),
                        rs.getString("tip_utakmice"),
                        rs.getString("mjesto_odigravanja")
                    );
                }
                return null;
            }
        }
    }

}
