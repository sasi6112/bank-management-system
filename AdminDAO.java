package org.bank.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class AdminDAO {
	private static final String adminlogin ="select * from admin_login where Admin_Email=? and PIN=?";
	public boolean adminLogin(String email,int pin)
	{
		boolean condition=false;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=
					DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedStatement=connection.prepareStatement(adminlogin);
			preparedStatement.setString(1, email);
			preparedStatement.setInt(2, pin);
			ResultSet resultset=preparedStatement.executeQuery();
			if(resultset.next())
			{
				condition=true;
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return condition;
	}
}
