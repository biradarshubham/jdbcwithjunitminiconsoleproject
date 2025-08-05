package com.ty.dao;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
    private static final String URL = "jdbc:postgresql://localhost:5432/firstjdbcdatabase";
    private static final String USER = "postgres";
    private static final String PASSWORD = "sql123";

    public static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

