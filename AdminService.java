package org.bank.service;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

import org.bank.dao.AdminDAO;
import org.bank.dao.CustomerDAO;
import org.bank.dto.CustomerDetails;

public class AdminService {
	Scanner s=new Scanner(System.in);
	AdminDAO admin=new AdminDAO();
	CustomerService cs=new CustomerService();
	CustomerDAO cdao=new CustomerDAO();
	
public void adminlogin()
{
	System.out.println("Enter Email to login");
	String email=s.next();
	System.out.println("Enter Pin to login");
	int pin=s.nextInt();
	if(admin.adminLogin(email,pin))
	{
		System.out.println("Login sucessfull..");
		adminfunctionalities();
	}
	else {
		System.out.println("Invalid Credintials");
	}	
}
public void adminfunctionalities()
{
	System.out.println("\n Enter \n 1.For accept or Reject Account Request \n 2.For accept or Reject account closing request");
	switch(s.nextInt())
	{
	case 1:
		acceptorrejectaccountrequest();
		break;
	case 2:
	break;
	default:
		System.out.println("Invalid choice");
		break;
	} 
}
public void acceptorrejectaccountrequest()
{
	List<CustomerDetails>list=cs.getlist();
	int count=1;
	for(CustomerDetails cd:list)
	{
		System.out.println(count++);
		System.out.println(cd);
	}
	System.out.println("Choose the Serial Number");
	int sno=s.nextInt()-1;
	CustomerDetails cd=list.get(sno);
	System.out.println(cd);
//	for(CustomerDetails cid:list)
//	{
//		if(sno==cid.getCustomerid())
//		{
//			 cd=cid;
//			 break;
//		}
//	}
	System.out.println("Choose an option");
	System.out.println("Enter 1 FOr Accept");
	System.out.println("Enter 2 FOr reject");
	switch(s.nextInt()){
	case 1:
		acceptaccount(cd);
		
		break;
	case 2:
		rejectAccount(cd);
		break;
	}
}
public void acceptaccount(CustomerDetails cd)
{
	Random r=new Random();
	long accountnumber;
	int pin;
	accountnumber=r.nextInt(10000000);
	if(accountnumber<1000000)
	{
		accountnumber+=1000000;
	}
	pin=1000+r.nextInt(9000);
	if(cs.updatecustomerdetailsusingid(cd.getCustomerid(), accountnumber, pin))
	{
		System.out.println("Customer Name :"+cd.getCustomername());
		System.out.println("Account number :"+accountnumber);
		System.out.println("PIN :"+pin);
	}
	else {
		System.out.println("Server 500");
	}
}
public void rejectAccount(CustomerDetails cd)
{
	if(cs.deletecustomerusingid(cd.getCustomerid()))
	{
		System.out.println("Account is sucessfully rejected...");
	}
	else {
		System.out.println("Server 500");
	}
}
}
