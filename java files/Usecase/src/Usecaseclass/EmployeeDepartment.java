package Usecaseclass;
import java.util.HashMap;
public class EmployeeDepartment {
	private HashMap<Integer, String> employeeMap;

    public EmployeeDepartment() {
        employeeMap = new HashMap<Integer, String>();
    }

    public void addEmployee(int id, String department) {
        employeeMap.put(id, department);
    }
    public HashMap<Integer, String> getEmployeeDepartments() {
        return employeeMap;
    }
}
