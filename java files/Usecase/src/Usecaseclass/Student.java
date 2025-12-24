package Usecaseclass;

public class Student {
	String name;
    int rollNo;
    String grade;

    // Default Constructor
    Student() {
        name = "Not Assigned";
        rollNo = 0;
        grade = "Not Assigned";
    }

    // Parameterized Constructor
    Student(String name, int rollNo, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;

}
}