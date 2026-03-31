package com.av_prj_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Pratice_Session_2 {
	public void data() {
try{
	Class.forName("com.mysql.cj.jdbc.Driver");
    
	Connection capulator = DriverManager.getConnection("jdbc:mysql://localhost:3306/Adv_Java_Prj1","root","root");
	
	Statement caller = capulator.createStatement();
	
    ResultSet output = caller.executeQuery(" select * from Google");
	
	while(output.next()) {
		System.out.println(output.getInt(1)+" : "+output.getString(2)+" : "+output.getInt(3));
	}
}catch(Exception e){
	e.printStackTrace();
}
	}
	public static void main(String[]args) {
		Pratice_Session_2 patrick = new Pratice_Session_2();
		patrick.data();
	}
}
