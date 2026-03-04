package com.klu.jdbcExample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Hello world!
 */
public class App {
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
            //Step4 : Execute Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            // STEP 5: Process Result
            while (rs.next()) {
              int srollno = rs.getInt("rollno");
              String sname = rs.getString("name");
              System.out.println(srollno + "" + sname);
            }             
            
            // STEP 6: Close Connection
            con.close();
            
          
        }catch(Exception e){
          
        }
        
        
    }
}