package Tasks;

public class TaskOperator2 {
 public static void main (String[] args){
  int amount=100;
  String status="Active";
 String condition= (amount>0 && status=="Active")? "Withdrawal": "deny";
  System.out.println(condition);
  int withdraw =20;
  System.out.println(condition=="Withdrawal" ? (amount-withdraw): amount);
}
}
