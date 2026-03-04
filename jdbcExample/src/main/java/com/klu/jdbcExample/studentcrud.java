package com.klu.jdbcExample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class studentcrud {
  
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        String url = "jdbc:mysql://localhost:3306/sample";
        String user = "root";
        String password = "deeps888";
        try {
          
            // STEP 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Step 2: create Connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Mysql Connected to Jdbc Program");
            Statement stmt = con.createStatement(); 
            
           /*1. Insert Record            
            //stmt.executeUpdate("insert into student values(5,'suneetha')");
            //System.out.println("Record Inserted");*/
            
            //2. update Record  
            stmt.executeUpdate("UPDATE student SET name = 'kenny' WHERE rollno = 1");
            System.out.println("Record updated");
            
            //2. delete Record  
            stmt.executeUpdate("DELETE FROM student WHERE rollno = 1");
            System.out.println("Record deleted");
            
            
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            //  print record
            while (rs.next()) {
              int srollno = rs.getInt("rollno");
              String sname = rs.getString("name");
              System.out.println(srollno + "" + sname);
            } 
            con.close();
        }
            catch(Exception e){
              
            }
            
  
    }           
  

}