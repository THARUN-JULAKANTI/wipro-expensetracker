package Usecaseclass;

public class Student {
	String name;
    int rollNo;
    String grade;

    Student() {
        name = "Not Assigned";
        rollNo = 0;
        grade = "Not Assigned";
    }

  
    Student(String name, int rollNo, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;

}
}