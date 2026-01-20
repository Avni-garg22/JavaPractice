package DSA;

public class CountFreq {
public static void main(String[] args) {
	String st="PrograMming";
	
	int[] freq=new int[256];
	st=st.toLowerCase();
	
	for(int i=0;i<st.length();i++) {
		
		freq[st.charAt(i)]++;
	}
	
	 boolean[] printed = new boolean[256];
	 
	for(int i=0;i<st.length();i++) {
		char ch=st.charAt(i);
		if(!printed[ch]) {
		System.out.println(st.charAt(i)+"="+freq[st.charAt(i)]);
		printed[ch]=true;
	  }
    }
  }
}
