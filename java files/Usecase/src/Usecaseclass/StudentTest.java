package Usecaseclass;

public class StudentTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   // Object using Default Constructor
        Student s1 = new Student();

        // Object using Parameterized Constructor
        Student s2 = new Student("Rahul", 101, "Grade 10");
        System.out.println("Student Name: " + s2.name);
        System.out.println("Student Name: " + s1.name);


	}

}
