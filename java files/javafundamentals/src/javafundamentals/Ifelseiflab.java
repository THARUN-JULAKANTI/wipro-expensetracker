package javafundamentals;

public class Ifelseiflab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int a = 25, b = 40, c = 30;
	        int marks = 78;
	        int number = -5;
	        int units = 120;
	        int studentMarks = 62;
	        int bill;

	        if (a > b && a > c) {
	            System.out.println("A is the largest");
	        } else if (b > a && b > c) {
	            System.out.println("B is the largest");
	        } else {
	            System.out.println("C is the largest");
	        }

	        if (marks >= 90) {
	            System.out.println("Grade: A");
	        } else if (marks >= 75) {
	            System.out.println("Grade: B");
	        } else if (marks >= 60) {
	            System.out.println("Grade: C");
	        } else {
	            System.out.println("Grade: D");
	        }

	        if (number > 0) {
	            System.out.println("Number is Positive");
	        } else if (number < 0) {
	            System.out.println("Number is Negative");
	        } else {
	            System.out.println("Number is Zero");
	        }

	        if (units < 50) {
	            bill = units * 1;
	        } else if (units < 100) {
	            bill = units * 2;
	        } else {
	            bill = units * 3;
	        }
	        System.out.println("Electricity Bill = " + bill);

	        if (studentMarks >= 75) {
	            System.out.println("Result: Distinction");
	        } else if (studentMarks >= 60) {
	            System.out.println("Result: First Class");
	        } else if (studentMarks >= 35) {
	            System.out.println("Result: Pass");
	        } else {
	            System.out.println("Result: Fail");
	        }


	}

}
