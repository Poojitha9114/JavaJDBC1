package com.staticcon;

import java.sql.Connection;
import java.sql.DriverManager;

public class StaticConnectionTest {

    public static void main(String[] args) {
        try {
            String url = "jdbc:mysql://localhost:3306/nnrg?useSSL=false&serverTimezone=UTC";
            String user = "nnrg_user";
            String pass = "nnrg123";

            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connection successful!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
