package com.esql.eSQLImpl;

// import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.esql.eSQLImpl.dao.MahasiswaDAO;
import com.esql.eSQLImpl.model.Mahasiswa;

import java.util.List;

@SpringBootApplication
public class App {
    public static void main(String[] args) {
        MahasiswaDAO dao = new MahasiswaDAO();

        // Membuat tabel jika belum ada
        dao.createTable();

        // Insert data
        dao.insert(new Mahasiswa(12345, "Budi", "Informatika"));
        dao.insert(new Mahasiswa(67890, "Siti", "Sistem Informasi"));

        // Tampilkan semua data
        List<Mahasiswa> list = dao.getAll();
        System.out.println("Data Mahasiswa:");
        for (Mahasiswa m : list) {
            System.out.println(m);
        }

        // Update data
        Mahasiswa mUpdate = new Mahasiswa(12345, "Budi Santoso", "Teknik Komputer");
        dao.update(mUpdate);

        // Delete data
        dao.delete(67890);

        // Tampilkan data setelah update dan delete
        System.out.println("\nSetelah Update dan Delete:");
        list = dao.getAll();
        for (Mahasiswa m : list) {
            System.out.println(m);
        }
    }
}