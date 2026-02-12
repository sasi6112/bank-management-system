package org.bank.dto;

public class CustomerDetails {
/*Customr_Id, Customer_Name, Customer_Mobile_Number, Customer_Adhar_Number, Customer_Pan_Number, 
 * Customer_Email_Id, Customer_Address,
 *  Customer_Designation, Customer_Account_Number,
 *   IFSC_Code, Branch, Type_Of_Account, 
 *   PIN, Gender*/
	private int customerid;
	private String customername;
	private long customermobilenumber;
	private long adharnumber;
	private String pannumber;
	private String emailid;
	private String address;
	private String designation;
	private long accountnumber;
	private int pin;
	private String ifsccode;
	private String branch;
	private String typeofaccount;
	private String gender;
	private double amount;
	public CustomerDetails()
	{
		
	}
	public CustomerDetails(int customerid, String customername, long customermobilenumber, long adharnumber,
			String pannumber, String emailid, String address, String designation, long accountnumber, int pin,
			String ifsccode, String branch, String typeofaccount, double amount, String gender) {
		this.customerid = customerid;
		this.customername = customername;
		this.customermobilenumber = customermobilenumber;
		this.adharnumber = adharnumber;
		this.pannumber = pannumber;
		this.emailid = emailid;
		this.address = address;
		this.designation = designation;
		this.accountnumber = accountnumber;
		this.pin = pin;
		this.ifsccode = ifsccode;
		this.branch = branch;
		this.typeofaccount = typeofaccount;
		this.amount = amount;
		this.gender = gender;
	}
	public int getCustomerid() {
		return customerid;
	}
	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public long getCustomermobilenumber() {
		return customermobilenumber;
	}
	public void setCustomermobilenumber(long customermobilenumber) {
		this.customermobilenumber = customermobilenumber;
	}
	public long getAdharnumber() {
		return adharnumber;
	}
	public void setAdharnumber(long adharnumber) {
		this.adharnumber = adharnumber;
	}
	public String getPannumber() {
		return pannumber;
	}
	public void setPannumber(String pannumber) {
		this.pannumber = pannumber;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public long getAccountnumber() {
		return accountnumber;
	}
	public void setAccountnumber(long accountnumber) {
		this.accountnumber = accountnumber;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	public String getIfsccode() {
		return ifsccode;
	}
	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getTypeofaccount() {
		return typeofaccount;
	}
	public void setTypeofaccount(String typeofaccount) {
		this.typeofaccount = typeofaccount;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "CustomerDetails [customerid=" + customerid + ", customername=" + customername
				+ ", customermobilenumber=" + customermobilenumber + ", adharnumber=" + adharnumber + ", pannumber="
				+ pannumber + ", emailid=" + emailid + ", address=" + address + ", designation=" + designation
				+ ", accountnumber=" + accountnumber + ", pin=" + pin + ", ifsccode=" + ifsccode + ", branch=" + branch
				+ ", typeofaccount=" + typeofaccount + ", amount=" + amount + ", gender=" + gender + "]";
	}
}
