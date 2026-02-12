package org.bank.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import org.bank.dto.CustomerDetails;

import com.mysql.cj.protocol.Resultset;

public class CustomerDAO {
	/*Customr_Id, Customer_Name, Customer_Mobile_Number, Customer_Adhar_Number, Customer_Pan_Number, 
	 * Customer_Email_Id, Customer_Address,
	 *  Customer_Designation, Customer_Account_Number,
	 *   IFSC_Code, Branch, Type_Of_Account, 
	 *   PIN, Gender*/
	private static final String insert_details="insert into bank_customer_details(Customer_Name,Customer_Mobile_Number,Customer_Adhar_Number,"
			+ "Customer_Pan_Number,Customer_Email_Id,Customer_Address,Customer_Designation,IFSC_Code,Branch,Type_Of_Account,Gender,Amount) values(?,?,?,?,?,?,?,?,?,?,?,?)";
	private static final String select_all="select *from bank_customer_details";
	private static final String customer_login="select *from bank_customer_details where (Customer_Email_Id=? or Customer_Mobile_Number=?) and PIN=?";
	private static final String get_AmmountbasedonAccountno="select *from bank_customer_details where Customer_Account_Number=? ";
	private static final String updateAmountInuseraccountnumber="update bank_customer_details set Amount=? where Customer_Account_Number=?";
	private static final String updatepin="update bank_customer_details set PIN=? where Customer_Account_Number=?";
	private static final String get_customerdetailswhereaccountnumberisnullpinnull="select *from bank_customer_details where Customer_Account_Number is null and Pin is null ";
	private static final String updatepinaccountnumber="update bank_customer_details set Customer_Account_Number=?,PIN=? where Customr_Id=?";
	private static final String rejectaccount="DELETE FROM bank_customer_details WHERE Customr_Id=?";
	public void insertCustomerDetails( CustomerDetails customerDetails) 
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedstatemnet=connection.prepareStatement(insert_details);
			preparedstatemnet.setString(1,customerDetails.getCustomername());
			preparedstatemnet.setLong(2,customerDetails.getCustomermobilenumber());
			preparedstatemnet.setLong(3,customerDetails.getAdharnumber());
			preparedstatemnet.setString(4,customerDetails.getPannumber());
			preparedstatemnet.setString(5,customerDetails.getEmailid());
			preparedstatemnet.setString(6,customerDetails.getAddress());
			preparedstatemnet.setString(7,customerDetails.getDesignation());
			preparedstatemnet.setString(8,customerDetails.getIfsccode());
			preparedstatemnet.setString(9,customerDetails.getBranch());
			preparedstatemnet.setString(10,customerDetails.getTypeofaccount());
			preparedstatemnet.setString(11,customerDetails.getGender());
			preparedstatemnet.setDouble(12,customerDetails.getAmount());
			int result=preparedstatemnet.executeUpdate();
			if(result>0)
			{
				System.out.println("sucessfullyy...inserted");
			}
			else {
				System.out.println("not sucessfullyy...inserted");
			}
					
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public  List<CustomerDetails> getAllCustomerDetails() {
		/*select *from bank details*/
		List<CustomerDetails> listOfCustomerDetails=new ArrayList<CustomerDetails>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedStatement=connection.prepareStatement(select_all);
			 ResultSet resultset=preparedStatement.executeQuery();
			 if(resultset.isBeforeFirst())
			 {
				 while(resultset.next())
				 {
					 CustomerDetails customerdetails=new CustomerDetails();
					 customerdetails.setAdharnumber(resultset.getLong("Customer_Adhar_Number"));
					 customerdetails.setPannumber(resultset.getString("Customer_Pan_Number"));
					 customerdetails.setCustomermobilenumber(resultset.getLong("Customer_Mobile_Number"));
					 customerdetails.setEmailid(resultset.getString("Customer_Email_Id"));
					 listOfCustomerDetails.add(customerdetails);
					 
				 } 
			 }
			 else {
				 System.out.println("there is no data in table");
			 }
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return listOfCustomerDetails;
	}
	public CustomerDetails getCustomerDetailsByUsingEmailOrMobileNumberAndPin(String emailormobilenumber,int pin)
	{
		CustomerDetails customerDetails=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=
			DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedStatement=connection.prepareStatement(customer_login);
			preparedStatement.setString(1, emailormobilenumber);
			preparedStatement.setString(2, emailormobilenumber);
			preparedStatement.setInt(3, pin);
			ResultSet resultset=preparedStatement.executeQuery();
			if(resultset.next())
			{
			    customerDetails=new CustomerDetails();
				customerDetails.setGender(resultset.getString("Gender"));
				customerDetails.setCustomername(resultset.getString("Customer_Name"));
				customerDetails.setAccountnumber(resultset.getLong("Customer_Account_Number"));
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return customerDetails;
	}
	public CustomerDetails getCustomerDetailsAccountNumber(Long accountnumber)
	{
		/* select *from bank_customer_details where Customer_Account_Number=?*/
		CustomerDetails customerDetails=null;
		
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection connection=
				DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
				PreparedStatement preparedStatement=connection.prepareStatement(get_AmmountbasedonAccountno);
				preparedStatement.setLong(1, accountnumber);
				ResultSet resultset=preparedStatement.executeQuery();
				if(resultset.next())
				{
					customerDetails=new CustomerDetails();
					customerDetails.setAmount(resultset.getInt("Amount"));
					//customerDetails.setAccountnumber(resultset.getInt("PIN"));
				}
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return customerDetails;
	}
	public boolean updateAmountByusingAccountNumber(long accountnumber,double balanceamount)
	{
		// boolean condition=false;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=
			DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedStatement=connection.prepareStatement(updateAmountInuseraccountnumber);
			preparedStatement.setDouble(1, balanceamount);
			preparedStatement.setLong(2, accountnumber);
			int result=preparedStatement.executeUpdate();
			if(result>0)
			{
				return true;
			}
			else {
				return false;
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
	public boolean changepinBasedAccountNumber(long accountnumber,int pin)
	{
		boolean condition=false;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=
					DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedStatement=connection.prepareStatement(updatepin);
			preparedStatement.setInt(1, pin);
			preparedStatement.setLong(2, accountnumber);
			int result=preparedStatement.executeUpdate();
			if(result>0)
			{
				condition= true;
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
	public List<CustomerDetails> getcustomerdetails()
	{
		List<CustomerDetails> listOfCustomerDetails=new ArrayList<CustomerDetails>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedStatement=connection.prepareStatement(get_customerdetailswhereaccountnumberisnullpinnull);
			ResultSet resultset=preparedStatement.executeQuery();
			 if(resultset.isBeforeFirst())
			 {
				 while(resultset.next())
				 {
					 CustomerDetails customerdetails=new CustomerDetails();
					 customerdetails.setCustomerid(resultset.getInt("Customr_Id"));
					 customerdetails.setCustomername(resultset.getString("Customer_Name"));
					 customerdetails.setCustomermobilenumber(resultset.getLong("Customer_Mobile_Number"));
					 customerdetails.setAdharnumber(resultset.getLong("Customer_Adhar_Number"));
					 customerdetails.setPannumber(resultset.getString("Customer_Pan_Number"));
					// customerdetails.setCustomermobilenumber(resultset.getLong("Customer_Mobile_Number"));
					 customerdetails.setEmailid(resultset.getString("Customer_Email_Id"));
					 customerdetails.setAddress(resultset.getString("Customer_Address"));
					 customerdetails.setDesignation(resultset.getString("Customer_Designation"));
					 customerdetails.setAccountnumber(resultset.getLong("Customer_Account_Number"));
					 customerdetails.setIfsccode(resultset.getString("IFSC_Code"));
					 customerdetails.setBranch(resultset.getString("Branch"));
					 customerdetails.setTypeofaccount(resultset.getString("Type_Of_Account"));
					 customerdetails.setPin(resultset.getInt("PIN"));
					 customerdetails.setGender(resultset.getString("Gender"));
					 customerdetails.setAmount(resultset.getDouble("Amount"));
					 listOfCustomerDetails.add(customerdetails);	 
				 } 
			 }
//			 else {
//				 System.out.println("There is no customer data is null");
//			 }
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return listOfCustomerDetails;
	}
	public boolean acceptcustomer(int id,long accountnumber,int pin)
	{
		boolean condition=false;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedStatement=connection.prepareStatement(updatepinaccountnumber);
			preparedStatement.setLong(1,accountnumber);
			preparedStatement.setInt(2,pin);
			preparedStatement.setInt(3, id);
			int result=preparedStatement.executeUpdate();
			if(result>0)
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
	public boolean rejectAccount(int id)
	{
		boolean condition=false;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/a15_bank_managment_system?user=root&password=root");
			PreparedStatement preparedStatement=connection.prepareStatement(rejectaccount);
			preparedStatement.setInt(1, id);
			int result=preparedStatement.executeUpdate();
			if(result>0)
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
