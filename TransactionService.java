package org.bank.service;

import java.util.ArrayList;

import org.bank.dao.TransactionDAO;
import org.bank.dto.TransactionDTO;

public class TransactionService {
TransactionDAO transactionDAO=new TransactionDAO();
public void insertTransactionDetails(TransactionDTO transaction)
{
	if(!transactionDAO.insertTransactionDetails(transaction))
	{
		System.out.println("Server Error 500");
	}
}
public  ArrayList<TransactionDTO> statementTransaction(long accountnumber)
{
	ArrayList<TransactionDTO>transac=transactionDAO.transactionstatement(accountnumber);
	
		return transac;
}
}
