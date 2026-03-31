package com.av_prj_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Prepared_Statment {
	public static void main(String[]args) {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection cb = DriverManager.getConnection("jdbc:mysql://localhost:3306/Adv_Java_Prj1","root","root");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Employee ID which you want to update:");
		int eid = sc.nextInt();
		Statement st = cb.createStatement();
		ResultSet rs = st.executeQuery("Select * from Google where eid ="+eid);
		if(rs.next()){
			System.out.println("Enter new Salary for Employee ID ="+eid);
			int eSalary = sc.nextInt();
			PreparedStatement pst = cb.prepareStatement("Update Google set esalary=? where eid=?");
			pst.setInt(1,eSalary);
			pst.setInt(2,eid);
			int i = pst.executeUpdate();
			System.out.println("Your Data Entered Sucessfully");
		}else {
			System.out.println("Student ID not found in Database");
		}
}catch(Exception e) {
	e.printStackTrace();
}
}
}
