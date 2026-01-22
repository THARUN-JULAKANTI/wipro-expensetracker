package com.training.model;

public class Loan {
String customerName;
String loanAmount;
public Loan(String customerName, String loanAmount) {
	super();
	this.customerName = customerName;
	this.loanAmount = loanAmount;
}
public Loan() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Loan [customerName=" + customerName + ", loanAmount=" + loanAmount + "]";
}
}
