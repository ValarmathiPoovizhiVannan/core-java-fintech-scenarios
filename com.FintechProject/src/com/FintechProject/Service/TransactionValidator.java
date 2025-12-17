package com.FintechProject.Service;

import com.FintechProject.Enum.TransactionStatus;
import com.FintechProject.Model.Transaction;

public class TransactionValidator {
	
public void validate(Transaction txn) {
	if(txn.getAmount()<=0) {
		txn.setStatus(TransactionStatus.Reject);
	}
	else if(txn.getAmount()>100000) {
		txn.setStatus(TransactionStatus.Needs_Approve);
		
	}
	else {
		txn.setStatus(TransactionStatus.Success);
	}
	
}
}
