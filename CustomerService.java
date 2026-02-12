package org.bank.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import org.bank.dao.CustomerDAO;
import org.bank.dto.CustomerDetails;
import org.bank.dto.TransactionDTO;
import org.bank.exception.CustomerInvalidDataException;

public class CustomerService {
	CustomerDAO customerdao=new CustomerDAO();
	TransactionService transactionservice=new TransactionService();
	Scanner s=new Scanner(System.in);
	public void customerRegistration()
	{
		List<CustomerDetails> allcustomerdetails=customerdao.getAllCustomerDetails();
		System.out.println("enter the details.......");
		System.out.println("Enter the customer name");
		String name=s.next();
		for(int i=0;i<=name.length()-1;i++)
		{
			char ch=name.charAt(i);
			if(ch>='A'&&ch<='Z'||ch>='a'&&ch<='z')
			{
				
			}
			else {
				throw new CustomerInvalidDataException("Invalid name ");
				
			}
		}
		System.out.println("Enter the customer EmailId");
		String email=s.next();
		//long emailidcount=allcustomerdetails.stream().filter((customer->customer.getEmailid().equals(email))).count();
		while(true) {
		try {
			if(!(email.contains("@gmail.com")))
			{
				throw new CustomerInvalidDataException("Invalid Emailid");
			}
			int emailidcount = 0;
			for (CustomerDetails cd : allcustomerdetails) {
			    if (cd.getEmailid().equalsIgnoreCase(email)) {
			        emailidcount++;
			    }
			}

			if(emailidcount>0)
			{
				throw new CustomerInvalidDataException("The emailId already Existed");
			}
			break;
		}
		catch(CustomerInvalidDataException e)
		{
			System.out.println(e.getMessage());
			System.out.println("enter the emailId");
			email=s.next();
			
		}
		}
		
		System.out.println("Enter the customer Mobile Number");
		long mobileNumber=s.nextLong();
		while(true)
		{
			try {
			if(!(mobileNumber>=6000000000L&&mobileNumber<=9999999999L))
			{
				throw new CustomerInvalidDataException("Invalid Mobile Number");
			}
			int longcount=0;
			for(CustomerDetails cd:allcustomerdetails)
			{
				if(mobileNumber==cd.getCustomermobilenumber())
					longcount++;
			}
			if(longcount>0)
			{
				throw new CustomerInvalidDataException("Mobile number is already existed");
			}
			break;
			}
			catch(CustomerInvalidDataException e)
			{
				System.out.println(e.getMessage());
				System.out.println("re enter the mobile number");
				mobileNumber=s.nextLong();
			}
		}
	    //System.out.println("Enter the customer Adhar Number");
//		long adharNumber=s.nextLong();
//		long temp = adharNumber;
		System.out.println("Enter Aadhaar Number:");
		long adharNumber = s.nextLong();
		while(true){
		    try {
		        long temp = adharNumber;
		        int count = 0;

		        while(temp>0) {
		            long ld=temp%10; 
		            if (ld >=0&&ld<=9){
		                count++;
		                temp/=10;
		            } else{
		                throw new CustomerInvalidDataException("Invalid Aadhaar Number");
		            }
		        }
		        if(count!=12){
		            throw new CustomerInvalidDataException("Aadhaar Number must contain exactly 12 digits");
		        }
		        int adharnumbercount=0;
		        for(CustomerDetails cd:allcustomerdetails) {
		            if(cd.getAdharnumber()==adharNumber) {
		                adharnumbercount++;
		            }
		        }

		        if (adharnumbercount > 0) {
		            throw new CustomerInvalidDataException("Aadhaar Number already exists");
		        }

		        break;
		    } 
		    catch (CustomerInvalidDataException e) {
		        System.out.println(e.getMessage());
		        System.out.println("Re-enter Aadhaar Number:");
		        adharNumber = s.nextLong(); 
		    }
		}
		System.out.println("Enter PAN Number:");
		String pannumber=s.next();
		while(true){
		    try{
		        String vali="[A-Z]{5}[0-9]{4}[A-Z]";
		        int pannumbercount=0;
		        for(CustomerDetails cd:allcustomerdetails){
		            if(pannumber.equalsIgnoreCase(cd.getPannumber())){
		                pannumbercount++;
		            }
		        }
		        if(!pannumber.matches(vali)){
		            throw new CustomerInvalidDataException("Invalid PAN Number Format");
		        }
		        if(pannumbercount>0){
		            throw new CustomerInvalidDataException("PAN Number already exists");
		        }
		        break;
		    }catch(CustomerInvalidDataException e){
		        System.out.println(e.getMessage());
		        System.out.println("Re-enter PAN Number:");
		        pannumber=s.next();
		    }
		}

		System.out.println("Enter the customer Address");
		String address=s.next();
		System.out.println("Enter the Customer Designation");
		String designation=s.next();
		System.out.println("Enter the Customer Gender");
		String gender=s.next();
		if(gender.equalsIgnoreCase("male")||gender.equalsIgnoreCase("female")||gender.equalsIgnoreCase("Others"))
		{
			
		}
		else {
			throw new CustomerInvalidDataException("Invalid gender enter");
		}
		System.out.println("Enter the type of account");
		String typeOfAccount="";
		System.out.println("enter \n 1.savings account \n 2.current account");
		int choice=s.nextInt();
		switch(choice)
		{
		case 1:
			typeOfAccount="savingsaccount";
			break;
		case 2:
			typeOfAccount="current account";
			break;
		}
		System.out.println("Enter the Amount");
		double amount=s.nextDouble();
		CustomerDetails customerdetails=new CustomerDetails();
		customerdetails.setCustomername(name);
		customerdetails.setCustomermobilenumber(mobileNumber);
		customerdetails.setAdharnumber(adharNumber);
		customerdetails.setPannumber(pannumber);
		customerdetails.setEmailid(email);
		customerdetails.setAddress(address);
		customerdetails.setDesignation(designation);
		customerdetails.setIfsccode("JSP14300");
		customerdetails.setBranch("jntu");
		customerdetails.setTypeofaccount(typeOfAccount);
		customerdetails.setGender(gender);
		customerdetails.setAmount(amount);
		customerdao.insertCustomerDetails(customerdetails);	
	}
	public void customerLogin()
	{
		System.out.println("Enter Customer Emailid Or Mobile Number");
		String emailidormobilenumber=s.next();
		System.out.println("Enter Customer Pin");
		int pin=s.nextInt();
		CustomerDetails customerdetails=customerdao.getCustomerDetailsByUsingEmailOrMobileNumberAndPin(emailidormobilenumber, pin);  
		if(customerdetails!=null)
		{
			if(customerdetails.getGender().equalsIgnoreCase("male"))
			{
				System.out.println("Welcome Mr:"+customerdetails.getCustomername());
				//customerOperations(pin);
			}
			else if(customerdetails.getGender().equalsIgnoreCase("Female"))
			{
				System.out.println("Welcome Ms:"+customerdetails.getCustomername());
				//customerOperations(pin);
			}
			else {
				System.out.println("Welcome madam:"+customerdetails.getCustomername());
				//customerOperations(pin);
			}
			customerOperations(customerdetails);
		}
		else {
			System.out.println("Invalid Data ");
		}	
	}
	public void customerOperations(CustomerDetails customerdetails)
	{
		System.out.println("Enter \n 1. For Credit \n 2. For Debit \n 3. For Check Balance \n 4. For Statement \n 5. For Close Account \n 6. For Change PIN");
		switch(s.nextInt())
		{
		case 1:
			System.out.println("Credit");
			credit(customerdetails);
			break;
		case 2:
			System.out.println("Debit");
			debit(customerdetails);
			break;
		case 3:
			System.out.println("Check Balance");
			checkBalance(customerdetails);
			break;
		case 4:
			System.out.println("Statement");
			statement(customerdetails);
			break;
		case 5:
			System.out.println("Close Account");
			break;
		case 6:
			System.out.println("Change PIN");
			changePin(customerdetails);
			break;
		default:
				System.out.println("Invalid REQUEST");
		}
	}

	public void debit(CustomerDetails customerdetails)
	{
		System.out.println("Enter the Account Number");
		long accountNumber=s.nextLong();
		CustomerDetails customerdetails1=customerdao.getCustomerDetailsAccountNumber(accountNumber);
			if(customerdetails!=null&&accountNumber==customerdetails.getAccountnumber())
			{
				System.out.println("Enter the amount");
				double amount=s.nextDouble();
				double moneydb=customerdetails1.getAmount();
				if(amount<=moneydb)
				{
					double balance=moneydb-amount;
					if(customerdao.updateAmountByusingAccountNumber(accountNumber, balance))
					{
						TransactionDTO transaction=new TransactionDTO();
						transaction.setTransactionType("Debit");
						transaction.setTransactionDate(LocalDate.now());
						transaction.setTransactionTime(LocalTime.now());
						transaction.setTransactionAmount(amount);
						transaction.setBalance(balance);
						transaction.setAccountNumber(accountNumber);
						transactionservice.insertTransactionDetails(transaction); 
						System.out.println("Amount debited sucessfully...");
					}
					else {
						System.out.println("Server 500");
					}
				}
				else {
					System.out.println("Insufficient balance");
				}
			}
			else {
				System.out.println("Invalid AccountNumber");
			}
		}
	public void credit(CustomerDetails customerdetails)
	{
		System.out.println("Enter the Account number");
		long userAccountnumber=s.nextLong();
		CustomerDetails customerdetails1=customerdao.getCustomerDetailsAccountNumber(userAccountnumber);
		if(customerdetails1!=null&&userAccountnumber==customerdetails.getAccountnumber())
		{
			System.out.println("Ente the amount to Credit");
			double amount=s.nextDouble();
			double balance=amount+customerdetails1.getAmount();
			if(customerdao.updateAmountByusingAccountNumber(userAccountnumber, balance))
			{
				TransactionDTO transaction=new TransactionDTO();
				transaction.setTransactionType("Credited");
				transaction.setTransactionDate(LocalDate.now());
				transaction.setTransactionTime(LocalTime.now());
				transaction.setTransactionAmount(amount);
				transaction.setBalance(balance);
				transaction.setAccountNumber(userAccountnumber);
				transactionservice.insertTransactionDetails(transaction); 
				System.out.println("Amount credited sucessfully...");
			}
			else {
				System.out.println("Server 500 Error");
			}
			
		}
		else {
			System.out.println("Invalid AccountNumber...");
		}
	}
	public void checkBalance(CustomerDetails customerdetails)
	{
		CustomerDetails customerdetails1=customerdao.getCustomerDetailsAccountNumber(customerdetails.getAccountnumber());
		System.out.println("Balace : "+customerdetails1.getAmount());
	}
    public void statement(CustomerDetails customerdetails)
    {
    	ArrayList<TransactionDTO> statementtransac=transactionservice.statementTransaction(customerdetails.getAccountnumber());
    	if(statementtransac!=null)
    	{
    		for(TransactionDTO transaction:statementtransac)
    		{
    			System.out.println(transaction);
    		}
    	}
    	else {
    		System.out.println("There is no transaction on that data");
    	}
    }
    public void changePin(CustomerDetails customerdetails)
    {
    	System.out.println("Enter new PIN");
    	int pin=s.nextInt();
    	if(customerdao.changepinBasedAccountNumber(customerdetails.getAccountnumber(), pin))
    	{
    		System.out.println("Pin is updated..sucessfully...");
    	}
    	else {
    		System.out.println("Server 500");
    	}
    	
    }
    public List<CustomerDetails> getlist()
    {
    	List<CustomerDetails> listOfCustomerDetails=customerdao.getcustomerdetails();
    	if(!listOfCustomerDetails.isEmpty())
    	{
    		return listOfCustomerDetails;
    	}
    	else {
    		return null;
    	}
    }
    public boolean updatecustomerdetailsusingid(int cid,long accountnumber,int pin)
    {
    	if(customerdao.acceptcustomer(cid, accountnumber, pin))
    	{
    		return true;
    	}
    	else {
    		return false;
    	}
    }
    public boolean deletecustomerusingid(int cid)
    {
    	if(customerdao.rejectAccount(cid))
    	{
    		return true;
    	}
    	else {
    		return false;
    	}
    	
    }
}


