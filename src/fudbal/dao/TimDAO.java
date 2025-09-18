package fudbal.dao;

import fudbal.Tim;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TimDAO {

    private final Connection conn;

    public TimDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Tim> getAll() throws SQLException {
        List<Tim> timovi = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM timovi")) {

            while (rs.next()) {
                Tim tim = new Tim(
                    rs.getInt("tim_id"),
                    rs.getString("naziv"),
                    rs.getString("grad"),
                    rs.getInt("godina_osnivanja"),
                    rs.getString("stadion")
                );
                timovi.add(tim);
            }
        }
        return timovi;
    }

    public void create(Tim tim) throws SQLException {
        String sql = "INSERT INTO timovi (naziv, grad, godina_osnivanja, stadion) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tim.getNaziv());
            ps.setString(2, tim.getGrad());
            ps.setInt(3, tim.getGodinaOsnivanja());
            ps.setString(4, tim.getStadion());
            ps.executeUpdate();
        }
    }

    public void update(Tim tim) throws SQLException {
        String sql = "UPDATE timovi SET naziv=?, grad=?, godina_osnivanja=?, stadion=? WHERE tim_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tim.getNaziv());
            ps.setString(2, tim.getGrad());
            ps.setInt(3, tim.getGodinaOsnivanja());
            ps.setString(4, tim.getStadion());
            ps.setInt(5, tim.getTimId());
            ps.executeUpdate();
        }
    }

    public void delete(int timId) throws SQLException {
        String sql = "DELETE FROM timovi WHERE tim_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, timId);
            ps.executeUpdate();
        }
    }
    
    public Tim getById(int id) throws SQLException {
        String sql = "SELECT * FROM timovi WHERE tim_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Tim(
                        rs.getInt("tim_id"),
                        rs.getString("naziv"),
                        rs.getString("grad"),
                        rs.getInt("godina_osnivanja"),
                        rs.getString("stadion")
                    );
                }
                return null;
            }
        }
    }

}
