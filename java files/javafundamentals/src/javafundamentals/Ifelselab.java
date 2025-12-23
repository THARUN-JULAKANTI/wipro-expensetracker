package javafundamentals;

public class Ifelselab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 25;
        int b = 40;
        int number = 15;
        int year = 2024;
        int marks = 45;

        if (a > b) {
            System.out.println("A is greater than B");
        } else {
            System.out.println("B is greater than A");
        }

        if (number % 5 == 0) {
            System.out.println("Number is divisible by 5");
        } else {
            System.out.println("Number is not divisible by 5");
        }

        if (year % 4 == 0) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }

        if (marks >= 35) {
            System.out.println("Student Passed");
        } else {
            System.out.println("Student Failed");
        }

        if (number % 3 == 0) {
            System.out.println("Number is a multiple of 3");
        } else {
            System.out.println("Number is not a multiple of 3");
        }


	}

}
