package Usecaseclass;
import java.util.HashSet;
public class AttendenceTracker {

    private HashSet<Integer> employeeIds;

    void AttendanceTracker() {
        employeeIds = new HashSet<>();
    }

    public void markAttendance(int id) {
        employeeIds.add(id);
    }

    public HashSet<Integer> getPresentEmployees() {
        return employeeIds;
    }
}
