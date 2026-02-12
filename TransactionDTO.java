package org.bank.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class TransactionDTO {
	private long transactionId;
	private String transactionType;
	private LocalDate transactionDate;
	private LocalTime transactionTime;
	private double transactionAmount;
	private double balance;
	private long accountNumber;
	public TransactionDTO() {
		super();
	}
	public TransactionDTO(long transactionId, String transactionType, LocalDate transactionDate,
			LocalTime transactionTime, double transactionAmount, double balance, long accountNumber) {
		super();
		this.transactionId = transactionId;
		this.transactionType = transactionType;
		this.transactionDate = transactionDate;
		this.transactionTime = transactionTime;
		this.transactionAmount = transactionAmount;
		this.balance = balance;
		this.accountNumber = accountNumber;
	}
	public long getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(long transactionId) {
		this.transactionId = transactionId;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public LocalDate getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}
	public LocalTime getTransactionTime() {
		return transactionTime;
	}
	public void setTransactionTime(LocalTime transactionTime) {
		this.transactionTime = transactionTime;
	}
	public double getTransactionAmount() {
		return transactionAmount;
	}
	public void setTransactionAmount(double transactionAmount) {
		this.transactionAmount = transactionAmount;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}
	@Override
	public String toString() {
		return "TransactionDTO [transactionId=" + transactionId + ", transactionType=" + transactionType
				+ ", transactionDate=" + transactionDate + ", transactionTime=" + transactionTime
				+ ", transactionAmount=" + transactionAmount + ", balance=" + balance + ", accountNumber="
				+ accountNumber + "]";
	}
	
}
