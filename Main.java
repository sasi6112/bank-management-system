package org.bank.main;
import java.util.Scanner;

import org.bank.service.AdminService;
import org.bank.service.CustomerService;

public class Main {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
//		String message="***----***🎉🎉 Welcome to RBI Bank 🎉🎉****---***";
//		for(int i=0;i<message.length();i++)
//		{
//			System.out.print(message.charAt(i));
//			 try {
//				Thread.sleep(200);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
		CustomerService  cs=new CustomerService ();
		AdminService ad=new AdminService();
		System.out.println("Enter \n 1. For Customer Registration"+ "\n 2.For Customer Login"+"\n 3.For Admin Login");
			switch(scanner.nextInt()) {
			case 1:
				System.out.println("Customer registration");
			    cs.customerRegistration();
				break;
			case 2:
				System.out.println("Customer login");
				cs.customerLogin();
				break;
			case 3:
				System.out.println("Admin login");
				ad.adminlogin();
				break;
			default:
				System.out.println("Invalid Request");
			}		
		}
	}



