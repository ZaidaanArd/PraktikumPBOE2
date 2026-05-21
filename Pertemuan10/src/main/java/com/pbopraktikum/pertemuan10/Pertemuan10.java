/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.pbopraktikum.pertemuan10;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Pertemuan10 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/"; 
        String dbName = "nama_database";   // ganti dengan nama database kamu
        String user = "root";              // default MySQL user
        String password = "";              // isi password MySQL kamu

        try {
            Connection conn = DriverManager.getConnection(url + dbName, user, password);
            System.out.println("Koneksi berhasil!");
            conn.close();
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}
