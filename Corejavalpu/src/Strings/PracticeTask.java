package Strings;
import java.lang.String;
import java.lang.StringBuilder;

public class PracticeTask {
public static void main(String[] args) {
	
	//String to lowercase without inbuilt method
	String s=new String("Hii");
	String s1="";
	
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		
		if(ch>='A' && ch<='Z') {
			ch=(char)(ch+32);
		}
		s1=s1+ch;
	}
	System.out.println(s1);
	
	
	//String to uppercase without inbuilt method
	String s2="java Script";
	String s3="";
	for(int j=0;j<s2.length();j++) {
		char ch=s2.charAt(j);
		
		if(ch>='a' && ch<='z') {
			ch=(char)(ch-32);
		}
		s3+=ch;
	}
	System.out.println(s3);
	
	//Program to count number of Vowels,Consonents,
	//Numbers and Special Characters in given String
	
	String s4="wow12 avi* hi@good";
	int vowel=0,consonents=0,sc=0,num=0;
	for(int a=0;a<s4.length();a++) {
		char ch=(char)s4.charAt(a);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
			vowel++;
		}else if(ch>='0' && ch<='9') {
			num++;
		}else if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
			consonents++;
		}else {
			sc++;
		}
			
	}
	System.out.println("vowels: "+ vowel+" numbers: "+num+" consonents: "+consonents+" Special char: "+ sc);
	
	//Program to count the Number of Spaces in Given String
	String s5="ok@ I11 don't Care  ";
	int count=0;
	for(int d=0;d<s5.length();d++) {
		char ch=s5.charAt(d);
		if(ch==' ') {
			count++;
		}
	}
  System.out.println(count);
  
  //Program to Convert Even Index character to UpperCase
  String s6="hi avi BabY You@ C12";
  String s7="";
  for(int f=0;f<s6.length();f=f+1) {
	  char ch=s6.charAt(f);
	  if(f%2==0 && ch >= 'a' && ch <= 'z') {
	   ch=(char) (ch-32);
	  }
	  s7+=ch;
  }
  System.out.println(s7);
  
  //Program to Convert Odd Index Characters to Lower Case
  String s8="wow 12Su @avIBABy";
  String s9="";
  for(int d=0;d<s8.length();d++) {
	  char ch=s8.charAt(d);
	  if(d%2!=0 && ch>='A' && ch<='Z') {
		  ch=(char)(ch+32);
	  }
	  s9+=ch;
  }
  System.out.println(s9);
  
  //Program to Convert Given String into String Array
  String[] ar=s8.split(" ");
  for(String word:ar) {
	  System.out.println(word);
  }
  
  //Program to Remove Space from String Using Built in Method
  String st="hi guddu girlie12";
  StringBuilder sb=new StringBuilder();
  for(int i=0;i<st.length();i++) {
	  char ch=st.charAt(i);
	  if(ch!=' ') {
		  sb.append(ch);
	  }
  }
  System.out.println(sb.toString());
  
  
  //Program to Remove Space from String Using In-Built in Method
  String st1="hi buddhu babys";
  String result=st1.replace(" ","");
  System.out.println(result);
  
  //Program to Print First and Last Character in a String
  String st2="wow babes";
  System.out.println(st2.charAt(0));
  System.out.println(st2.charAt(st2.length()-1));
  
  //Program to count Number of Words in Given String
  String st3=" wow girl u are gre4t! ";
  int i=0,j=1;
  int cou=0;
  while(j<st3.length()) {
	 if(st3.charAt(i)!=' ' && st3.charAt(j)==' ') {
		 cou++;
	 }
	 i++;
     j++;
}
  System.out.println(cou);
  
 //Program to Remove Vowel Present in Given String
  String st4="avi gu5 preti ueiou";
  String st5="";
  for(int p=0;p<st4.length();p++) {
	  char ch=st4.charAt(p);
	  if(ch!='a'&& ch!='e'&& ch!='i'&& ch!='o'&& ch!='u') {
		 st5+=ch;
	  }
  }
  System.out.println(st5);
  
  //Program to Remove Beginning and Ending Spaces
  String h="   ty all of you!  ";
  h=h.trim();
  System.out.println(h);
  
  //Program to Remove Beginning and Ending Spaces without inbuilt
  String z=" nhunh guhji jkl   ";
  int start=0,end=z.length()-1;
  while(start<=end && z.charAt(start)==' ') {
	  start++;
  }
  while(end>=start && z.charAt(end)==' ') {
	  end--;
  }
  z=z.substring(start,end+1);
  System.out.println(z);
  
  //Program to Remove Extra Spaces Using Built-In Method
  String f="   deldi hai   mere bhai  ki  ";
  f=f.replaceAll("\\s+"," ").trim();
  System.out.println(f);
  
  //Program to remove extra Spaces without using In-Built Method
  String su="    wow    girl you are  so good    ";
  String p="";
  
  boolean space=false;
  
  for( i=0;i<su.length();i++) {
	  char ch=su.charAt(i);
	  if(ch!=' ') {
		 p+=ch;
		 space=false;
	  } else  
	  {
		  if(!space && p.length()>0) {
			  p+=ch;
			  space=true;
		  }
	  }
  }
  
  System.out.println(p);
  
  //*----->Program to make 1st Letter in each word to UpperCase using split()
  
  String g="Avi good girl hai  ";
  String[] c=g.split(" ");
  for(String b:c) {
	  if(b.length()==0)continue;
	 char ch=b.charAt(0);
	 if(ch>='a' && ch<='z') {
	 ch=(char)(ch-32);
	 }
	 String newWord=ch+b.substring(1);
	 System.out.println(newWord);
	 
  }
  
  //Program to make 1st Letter in each word to UpperCase without using split()
  
  
  
  
}
}
