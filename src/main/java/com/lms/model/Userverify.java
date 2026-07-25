package com.lms.model;

import com.lms.db.DBconnection;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Userverify {

    Connection con = new DBconnection().DBconnection();

    public boolean Userverify(String username,String password){

        if(con==null){
            System.out.println("Connection Failed!");
            return false;
        }

        try {
            String query="select U_password from users where U_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,username);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                String query2=rs.getString("U_password");

                if(query2.equals(password)){
                    System.out.println("User found");
                    return true;
                }

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

            return false;
    }


}
