package com.FintechProject.Model;

import com.FintechProject.Enum.TransactionStatus;

public class Transaction{
	private String TransactionID;
	private String UserID;
	private double Amount;
	private TransactionStatus Status;
	
	public Transaction(String TransactionID, String UserID, double Amount ) {
		this.TransactionID=TransactionID;
		this.UserID=UserID;
		this.Amount=Amount;
		this.Status= TransactionStatus.Success;
		
}

	public double getAmount() {
		return Amount;
	}

	public TransactionStatus getStatus() {
		return Status;
	}

	public void setStatus(TransactionStatus status) {
		Status = status;
	}
	
	@Override
	public String toString() {
 		return TransactionID + "|" + UserID + "|" + "| Rs. " + Amount + "|" + Status ;
	}

}
