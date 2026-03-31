package com.av_prj_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Starting {

	public static void main(String[]args) {
		//To load the JDBC Driver you should go to Build path of your project then to the
        // library and to classPath and click on the add external jar lastly load your jar
        // by clicking on jar folder.
		try { 
			Class.forName("com.mysql.cj.jdbc.Driver");   // Used to load MYSQL JDBC driver class into memory.  
			
			// Why can't i use my own name in place of connection. {They are unchangeable}.
			Connection cb = DriverManager.getConnection("jdbc:mysql://localhost:3306/Adv_Java_Prj","root","root");
			// The above statement is used for creating connection between java program and MYSQL. 
			
			// Why can't i use my own name in place of Statement.{They are unchangeable}.
			Statement st = cb.createStatement();
			//create statements object that can be used to execute SQL Queries.
			
			// Why can't i use my own name in place of ResultSet.{They are unchangeable}.
			ResultSet rs= st.executeQuery(" select * from Dassault");
			// The above statement is used to show result that we have picked from MYSQL.
			
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" : "+rs.getString(2)+" : "+rs.getInt(3));
			}
		}catch (Exception e) {
			e.printStackTrace();
	}
}
}