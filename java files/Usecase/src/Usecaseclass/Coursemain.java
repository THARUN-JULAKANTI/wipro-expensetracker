package Usecaseclass;
import java.util.Scanner;
public class Coursemain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        CourseRegistration courseRegistration = new CourseRegistration();

        System.out.print("Enter number of courses: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Course ID: ");
            int id = sc.nextInt();
            courseRegistration.addCourseId(id);
        }

        System.out.println("Registered Course IDs:");
        System.out.println(courseRegistration.getRegisteredCourses());

        sc.close();
	}

}
