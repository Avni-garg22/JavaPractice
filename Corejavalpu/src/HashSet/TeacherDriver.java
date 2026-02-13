package HashSet;
import java.util.*;

public class TeacherDriver {
public static void main(String[] args) {
	LinkedHashSet<Teacher> h=new LinkedHashSet<>();
	h.add(new Teacher(101,"Avi"));
	h.add(new Teacher(106,"Avnni"));
	h.add(new Teacher(103,"shubbhhhvi"));
	h.add(new Teacher(104,"Avnni"));
	
	//hashset should be converted into list 
	
	List<Teacher> l=new ArrayList<>(h);
	Collections.sort(l,new TeacherComparator());
	
	System.out.println("aftr sorting: ");
	for(Teacher a:l) {
		System.out.println(a);
	}
}
}
