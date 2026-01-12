package Usecaseclass;
import java.util.ArrayList;
public class MarksManager{
	 private ArrayList<Integer> marksList;

	    public MarksManager() {
	        marksList = new ArrayList<Integer>();
	    }

	    public void addMark(int mark) {
	        marksList.add(mark);
	    }
	    public ArrayList<Integer> getAllMarks() {
	        return marksList;
	    }
}
