package com.av_prj_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Prepared_Statments {
	Connection d =null;    //Because the connection is private we convert it into public here.
	public void createConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver"); 
			
			d = DriverManager.getConnection("jdbc:mysql://localhost:3306/Adv_Java_Prj1","root","root");
			System.out.println("Connection created");
		}catch(Exception e){
		e.printStackTrace();
		}
	}
	
	public void insertData(Emp d1) {                        //To insert data into table.
		try {
			PreparedStatement pst = d.prepareStatement("insert into emp values(?,?)");
			pst.setInt(1, d1.getId());
			pst.setString(2, d1.getName());
			
			int i=pst.executeUpdate();
			if(i==1) {
				System.out.println("Data Inserted Sucessfully");
			}else {
				System.out.println("Data not inseted");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
public static void main(String[]args) {
	Prepared_Statments obj = new Prepared_Statments();
	obj.createConnection();
	Emp s = new Emp(2,"Srushti");
	obj.insertData(s);
}
}
