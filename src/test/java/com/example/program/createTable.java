package com.example.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class createTable {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
		Statement s=c.createStatement();
//		s.execute("create database bbmp");
//		c.close();
		
		Connection c1=DriverManager.getConnection("jdbc:mysql://localhost:3306/bbmp","root","root");
		Statement s1=c1.createStatement();
//		s1.execute("create table employee(id int primary key,name varchar(45) not null,phone bigint(15) not null unique)");
		
//		s1.execute("Insert into employee Values(124,'sangeetha',7484641781)");
//		s1.execute("Insert into employee Values(125,'Rajesh',7476906575)");
//		s1.execute("Insert into employee Values(126,'Ragul',74385643289)");
		
//		s1.execute("Update employee set name='Ragavi',phone=7439856741 where id=126");
//		s1.executeUpdate("Update employee set name='Ragav',phone=7424865876 where id=125");
//		
		//ResultSet r=s1.executeQuery("Select * from employee where id=125");
		ResultSet r=s1.executeQuery("Select * from employee");
//		r.next();
//		System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getLong(3));
//		r.next();
//		System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getLong(3));
//		while(r.next()) {
//			System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getLong(3));
//		}
		
//		s1.execute("delete from employee where id=124");
		s1.execute("delete from employee");
		
		
	}
    
}
