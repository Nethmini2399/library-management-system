package com.lms.db;

import java.sql.*;

public class DBconnection {

    public Connection DBconnection() {

        String url = "jdbc:mysql://localhost:3306/lmsys";
        String user = "root";
        String password = "1234";
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url,user,password);

            System.out.println("Connected to database successfully");

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return con;
    }

    public static void main(String[] args) {
        DBconnection DBconnection = new DBconnection();
        DBconnection.DBconnection();
    }

}
