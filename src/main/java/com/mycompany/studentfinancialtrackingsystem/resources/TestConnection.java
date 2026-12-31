package com.mycompany.studentfinancialtrackingsystem.resources;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();

        if (connection != null) {
            System.out.println("MySQL connection test: SUCCESS!");

        } else {
            System.out.println("MySQL connection test: FAILED!");
        }
    }
}
