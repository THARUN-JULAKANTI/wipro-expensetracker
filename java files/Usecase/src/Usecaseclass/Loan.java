package Usecaseclass;

public class Loan {

	    public double loanCalc(double amount, int years, double interestRate) {
	        double interest = amount * interestRate / 100;
	        double totalAmount = amount + interest;
	        int months = years * 12;
	        return totalAmount / months;
	    }

	    public double loanCalc(double amount, double interestRate) {
	        double interest = amount * interestRate / 100;
	        double totalAmount = amount + interest;
	        int months = 12;   // assuming 1 year
	        return totalAmount / months;
	    }
	}

