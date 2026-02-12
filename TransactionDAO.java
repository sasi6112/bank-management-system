package org.bank.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;

import org.bank.dto.TransactionDTO;

public class TransactionDAO {
private static final String insert_transaction_details="insert into tranction_details( Transaction_Type, Transaction_Date, Transaction_Time, Transaction_Ammount, Balance, Account_Number)"
		+ "values(?,?,?,?,?,?)";
private static  String get_statement="select* from tranction_details where Account_Number=?";
public boolean insertTransactionDetails(TransactionDTO transactiondetails) {
	boolean condition=false;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=
		DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
		PreparedStatement preparedStatement=connection.prepareStatement(insert_transaction_details);
		preparedStatement.setString(1,transactiondetails.getTransactionType());
		preparedStatement.setDate(2,Date.valueOf(transactiondetails.getTransactionDate()));
		preparedStatement.setTime(3,Time.valueOf(transactiondetails.getTransactionTime()));
		preparedStatement.setDouble(4, transactiondetails.getTransactionAmount());
		preparedStatement.setDouble(5, transactiondetails.getBalance());
		preparedStatement.setLong(6, transactiondetails.getAccountNumber());
		int result=preparedStatement.executeUpdate();
		if(result>0)
		{
			condition= true;
		}
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} 
		//catch (SQLException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
	return condition;	
}
public ArrayList<TransactionDTO>  transactionstatement(long accountnumber)
{
	ArrayList<TransactionDTO> transaction=new ArrayList<TransactionDTO>();
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=
		DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
		PreparedStatement preparedStatement=connection.prepareStatement(get_statement);
		preparedStatement.setLong(1,accountnumber);
		ResultSet resultset=preparedStatement.executeQuery();
		if(resultset.isBeforeFirst())
		{
			while(resultset.next())
			{
				TransactionDTO transac=new TransactionDTO();
				transac.setTransactionId(resultset.getInt("Transaction_Id"));
				transac.setTransactionType(resultset.getString("Transaction_Type"));
				transac.setTransactionDate(resultset.getDate("Transaction_Date").toLocalDate());
				transac.setTransactionTime(resultset.getTime("Transaction_Time").toLocalTime());
				transac.setTransactionAmount(resultset.getDouble("Transaction_Ammount"));
				transac.setBalance(resultset.getDouble("Balance"));
				transac.setAccountNumber(resultset.getLong("Account_Number"));
				transaction.add(transac);
				
			}
		}
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return transaction;
}
}
