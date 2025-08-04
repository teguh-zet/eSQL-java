package com.esql.eSQLImpl.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.esql.eSQLImpl.config.DatabaseConfig;
import com.esql.eSQLImpl.model.Mahasiswa;

public class MahasiswaDAO {

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS mahasiswa (" +
                     "nim INT PRIMARY KEY, " +
                     "nama VARCHAR(50), " +
                     "jurusan VARCHAR(30))";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insert(Mahasiswa mhs) {
        String sql = "INSERT INTO mahasiswa (nim, nama, jurusan) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, mhs.getNim());
            pstmt.setString(2, mhs.getNama());
            pstmt.setString(3, mhs.getJurusan());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Mahasiswa> getAll() {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Mahasiswa mhs = new Mahasiswa(
                    rs.getInt("nim"),
                    rs.getString("nama"),
                    rs.getString("jurusan")
                );
                list.add(mhs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void update(Mahasiswa mhs) {
        String sql = "UPDATE mahasiswa SET nama = ?, jurusan = ? WHERE nim = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, mhs.getNama());
            pstmt.setString(2, mhs.getJurusan());
            pstmt.setInt(3, mhs.getNim());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int nim) {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, nim);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAll() {
        String sql = "DELETE FROM mahasiswa";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}