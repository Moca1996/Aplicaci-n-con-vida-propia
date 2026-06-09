/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.empresa;

/**
 *
 * @author Usuario
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseHelper {

    private Connection conn;

    public DatabaseHelper() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/empresa",
                    "root",
                    "Admin$1234"
            );

        } catch (ClassNotFoundException | SQLException ex) {

            System.getLogger(DatabaseHelper.class.getName())
                    .log(System.Logger.Level.ERROR,
                            (String) null,
                            ex);
        }
    }

    public Connection getConnection() {
        return conn;
    }

    public void close() {

        try {

            if (conn != null) {
                conn.close();
            }

        } catch (SQLException ex) {

            System.getLogger(DatabaseHelper.class.getName())
                    .log(System.Logger.Level.ERROR,
                            (String) null,
                            ex);
        }
    }
}