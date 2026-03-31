package com.av_prj_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Update_Password {
public static void main(String[]args) {
	try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection cb = DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","root");
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the username:");
	String name = sc.next();
    Statement caller = cb.createStatement();
	ResultSet rs = caller.executeQuery(" select * from harry WHERE ENMAE = '"+name+"'");
	if(rs.next()) {
		System.out.println("Username is correct");
		PreparedStatement pst = cb.prepareStatement("Update harry set esalary=? where ENMAE=?");
		System.out.println("Enter Salary for User : "+name);
		int salary = sc.nextInt();
		pst.setInt(1,salary);
		pst.setString(2,name);
		int i = pst.executeUpdate();
		if(i==0) {
			System.out.println("Data Not Updtae");
		}else {
			System.out.println("Data Updated Successfully");
		}
	}else {
		System.out.println("Username is Wrong");
	}
	
	
}catch(Exception e) {
	e.printStackTrace();
}
}
}





//this is from UI


///Pranav Sarode from Local

//third cooment

