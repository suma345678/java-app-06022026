package com.codegynan.Day14.program;

import com.codegynan.Day14.bank.BankingOperation;
import com.codegynan.Day14.customexception.InsufficientBalanceException;

public class MainProgram {
	public static void main(String[] args){
		System.out.println("main started");
		try{
		BankingOperation bankingOperation = new BankingOperation();
		double availableBalance = bankingOperation.withdraw(10000,500);
		System.out.println("Transaction Successfull.");
		System.out.println("Current Balance is = INR " + availableBalance);
		double transferBalance = bankingOperation.transfer(10000,10000);
		System.out.println("Amount Transferred Successfull!");
		
		System.out.println("Transferred Balance is = INR " + transferBalance);
		
		
		}catch( InsufficientBalanceException insufficientBalanceException){
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			insufficientBalanceException.printStackTrace();
			System.out.println(insufficientBalanceException.getMessage1());
			
			
		}
		
		System.out.println("main ended");
	}
}
		