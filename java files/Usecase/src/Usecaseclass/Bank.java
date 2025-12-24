package Usecaseclass;

public class Bank {
	String accountHolder;
    double balance;

    // Default Constructor
    Bank() {
        balance = 0;
    }

    // Parameterized Constructor
    Bank(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
}
