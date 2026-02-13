package Exception;

import java.util.*;
public class Library{
    public static void main(String[] ars){
        Scanner s=new Scanner(System.in);
        System.out.println("Number of books already issued: ");
        int alreadyIssued=s.nextInt();
        
        System.out.println("Number of books he wants to issue: ");
        int want=s.nextInt();
        
        try{
            check(alreadyIssued,want);
            System.out.println("Issued  Successfully");
        }catch(BookLimitExceededException e){
            System.out.println(e.getMessage());
        }catch(IllegalArgumentException e){
            System.out.println("Argument you passed are not allowed");
        }finally{
            System.out.println("Library Transaction processed");
        }
    }
    
    public static void check(int i,int w) throws BookLimitExceededException{
       
        if(i+w>5){
            throw new BookLimitExceededException("Books are not allowed more than 5");
        }if(i<0 || w<0){
            throw new IllegalArgumentException();
        }
    }
}

class BookLimitExceededException extends Exception{
    BookLimitExceededException(String msg){
        super(msg);
    }
}