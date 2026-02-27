package com.sms.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.*;



public class DBConnection{
	private static String url="jdbc:mysql://localhost:3306/student_db";
	private static String user="root";
	private static String password="273006";
	public static Connection getConnection() {
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        return DriverManager.getConnection(url, user, password);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	}

	
