package com.FintechProject.Service;

import java.util.List;

import com.FintechProject.Model.Transaction;

public class TransactionProcess {
public TransactionValidator  validator = new TransactionValidator();

public void processTransaction(List<Transaction> transaction) {
	for(Transaction txt:transaction) {
		validator.validate(txt);
	}
	
}

	

}
