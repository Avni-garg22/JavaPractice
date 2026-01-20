//package TopBrainTest;
//
//public class Test2HasArelation {
//private String name;
////private Teacher teacher;
//
//Test2HasArelation(String name){
//	this.name=name;
////	this.teacher=teacher;
//}
//
//public String getname() {
//	return name;
//}
//
//private Teacher teacher=new Teacher("Meera","Mathematics");
//public Teacher getTeacher() {
//	return teacher;
//}
//
//class Teacher{
//	private String tname;
//	private String subject;
//	
//	Teacher(String tname,String subject){
//		this.tname=tname;
//		this.subject=subject;
//	}
//	
//	public String getTname() {
//		return tname;
//	}
//	
//	public String getSubject() {
//		return subject;
//	}
//}
//
//public static void main(String[] args) {
//	Test2HasArelation t=new Test2HasArelation("Green Valley School");
//	System.out.println(t.getname()+" -Teacher: "+t.getTeacher().getTname()+", Subject: "+t.getTeacher().getSubject());
//}
//}

package TopBrainTest;

public class Test2HasArelation {
	private String name;
	private Teacher teacher;
	

 Test2HasArelation(String name,Teacher teacher){
	 this.name=name;
	 this.teacher=teacher;
 }
 
 void display() {
	 System.out.println(name+" -Teacher: "+teacher.getTname()+" Subject: "+teacher.getsubject());
 }
 
 
 
 class Teacher{
	 private String tname;
	 private String subject;
	 Teacher(String tname, String subject){
		 this.tname=tname;
		 this.subject=subject;
	 }
	 
	 public String getTname() {
		 return tname;
	 }
	 public String getsubject() {
		 return subject;
	 }
 }
 
 public static void main(String[] args) {
	  Test2HasArelation outer = new Test2HasArelation("Dummy", null);

	        Teacher t = outer.new Teacher("Meera", "Mathematics");

	        Test2HasArelation test = new Test2HasArelation("Green Valley School", t);
	        test.display();
}
 
}