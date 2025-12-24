package Usecaseclass;

public class BankTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Bank acc1 = new Bank();
	        Bank acc2 = new Bank("Nithin", 5000);
	        System.out.println("Account Balance: " + acc2.balance);
	        System.out.println("Account Balance: " + acc1.balance);

	}

}
