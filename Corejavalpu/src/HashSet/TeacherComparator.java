package HashSet;
import java.util.*;

public class TeacherComparator implements Comparator<Teacher> {
	public int compare(Teacher t1,Teacher t2) {
		return t1.getName().compareTo(t2.getName());
	}

}
