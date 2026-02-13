package Exception;

import java.util.*;
class OnlineExam{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter registration number: ");
        String r=s.nextLine();
        System.out.println("Enter the password: ");
        String pass=s.nextLine();
        
        OnlineExam m=new OnlineExam();
        try{
        m.check(r,pass);
            System.out.println("Login successful");
        }catch(InvalidRegistrationException e){
            System.out.println(e.getMessage());
        }
        catch(NullPointerException e){
            System.out.println("passsword can't be null");
        } finally {
            System.out.println("Login attempt finished");
        }
        
    }
    
    public void check(String r,String p) throws InvalidRegistrationException{
        if(r==null|| r.length()<6){
            throw new InvalidRegistrationException("Invalid Registration number ");
        }else if(p==null|| p.trim().isEmpty()){
            throw new NullPointerException();
        }
    }
}

 class InvalidRegistrationException extends Exception{
    InvalidRegistrationException(String msg){
        super(msg);
    }
}
