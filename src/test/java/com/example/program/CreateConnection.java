package com.example.program;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;

//Create database..
public class CreateConnection {
public static void main(String args[]) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root"); // upcasting
	Statement s=c.createStatement();     //non-static method inside  the Connection
    s.execute("create database jspiders");
    System.out.println("Database is created");
    
}}
