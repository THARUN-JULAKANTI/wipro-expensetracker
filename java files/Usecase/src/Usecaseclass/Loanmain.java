package Usecaseclass;
import java.util.Scanner;
public class Loanmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);
        Loan loan = new Loan();

       
        System.out.print("Enter Home Loan Amount: ");
        double hAmount = sc.nextDouble();
        System.out.print("Enter Years: ");
        int hYears = sc.nextInt();
        System.out.print("Enter Interest %: ");
        double hInterest = sc.nextDouble();

        System.out.println("Monthly Home Loan EMI: "
                + loan.loanCalc(hAmount, hYears, hInterest));

        System.out.print("\nEnter Personal Loan Amount: ");
        double pAmount = sc.nextDouble();
        System.out.print("Enter Interest %: ");
        double pInterest = sc.nextDouble();

        System.out.println("Monthly Personal Loan EMI: "
                + loan.loanCalc(pAmount, pInterest));

        sc.close();
	}

}
