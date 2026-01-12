package Usecaseclass;
import java.util.Scanner;
public class Employeemain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        EmployeeDepartment employeeDepartment = new EmployeeDepartment();

	        System.out.print("Enter number of employees: ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        for (int i = 1; i <= n; i++) {
	            System.out.print("Enter Employee ID: ");
	            int id = sc.nextInt();
	            sc.nextLine();

	            System.out.print("Enter Department Name: ");
	            String dept = sc.nextLine();

	            employeeDepartment.addEmployee(id, dept);
	        }

	        System.out.println("Employee Department Details:");
	        System.out.println(employeeDepartment.getEmployeeDepartments());

	        sc.close();
	}

}
