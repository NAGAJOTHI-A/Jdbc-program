package com.example.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Dynamic {
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
	 
      Class.forName("com.mysql.cj.jdbc.Driver");
      Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/testyantra","root","root");
      /*
      PreparedStatement p1=c.prepareStatement("insert into employees values(?,?,?)");
      Scanner s=new Scanner(System.in);
      //insert
      System.out.println("Enter the id:");
      int i1=sc.nextInt();
      p1.setInt(1, i1);
      System.out.println("Enter the name:");
      String n1=s.nextLine();
      p1.setString(2, n1);
      System.out.println("Enter the phoneno:");
      Long ph1=sc.nextLong();
      p1.setLong(3, ph1);
      
      p1.execute(); */
      
     
      /* update
      PreparedStatement p2=c.prepareStatement("update employees set name=?,phoneno=? where id=?");
      System.out.println("Enter the updated name:");
      String n2=sc.next();
      p2.setString(1, n2);
      
      System.out.println("Enter the updated phoneno:");
      Long ph2=sc.nextLong();
      p2.setLong(2, ph2);
      
      System.out.println("Enter the id you want to change:");
      int i2=sc.nextInt();
      p2.setInt(3, i2);
      
      p2.execute();
      System.out.println("Updated Successfully");
       */
      
      /*
      //fetch data
      PreparedStatement p3=c.prepareStatement("select * from employees where id=?");
      System.out.println("Enter id you want to get other details");
      int i3=sc.nextInt();
      p3.setInt(1, i3);
      
      ResultSet r=p3.executeQuery();
      r.next();
      System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getLong(3)); */
      
      
      //delete
      PreparedStatement p4=c.prepareStatement("delete from employees where id=?");
      System.out.println("Enter id you want to delete");
      int i4=sc.nextInt();
      p4.setInt(1, i4);
      p4.execute();
      System.out.println("data deleted successfully");
      
	}

}
