package com.rssofttech;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DisplayStudents {
    public static final String DRIVER = "oracle.jdbc.driver.OracleDriver";
    public static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    public static final String USERNAME = "system";
    public static final String PASSWORD = "5252";

    public static final Connection getConnection(){
        Connection con = null;
        try{
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }catch (Exception e){
            e.printStackTrace();
        }
        return con;
    }

    public static void main(String[] args) {
        Connection con = getConnection();
        boolean flag = false;
        try{
            String query = "Select * from student";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("---------------------------------");
            System.out.printf("%-5s %-15s %-5s%n", "ID", "NAME", "AGE");
            System.out.println("---------------------------------");
            while (rs.next()){
                flag = true;
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.printf("%-5d %-15s %-5d%n", id, name, age);
            }
            System.out.println("---------------------------------");
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(con != null){
                try {
                    con.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }

        if(!flag){
            System.out.println("No records found");
        }
    }
}
