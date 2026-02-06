package com.codegynan.Day14.customexception;

public class InsufficientBalanceException extends Exception {
	@Override
	public String getMessage(){
		return "Sorry u have insufficient balance";
	}
	public String getMessage1(){
		return "Minimum balance of 1000 must be maintained";
	}
}