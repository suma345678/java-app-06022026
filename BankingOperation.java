package com.codegynan.Day14.bank;

import com.codegynan.Day14.customexception.InsufficientBalanceException;

public class BankingOperation{
	public double withdraw(double currentBalance , int withdrawlAmount) throws InsufficientBalanceException{
		if(withdrawlAmount > currentBalance){
			InsufficientBalanceException insufficientBalanceException = new  InsufficientBalanceException();
			
			throw insufficientBalanceException;
		}else{
			currentBalance -= withdrawlAmount;
		}
		
			return currentBalance;
		}
	
	public double transfer(double currentBalance , int transferAmount) throws InsufficientBalanceException{
	
		if(currentBalance - transferAmount < 1000){
			throw new InsufficientBalanceException();
		}else{
			currentBalance -= transferAmount;
	}
	
		return currentBalance;
	}
}

