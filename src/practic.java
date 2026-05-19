import java.util.Scanner;

public class practic {
	 
	public static String Reverse(String str)
	{
		 String str1="";
		 for(int i=str.length()-1;i>=0;i--)
		 {
			 str1=str1+str.charAt(i);
		 }
		 
		 return str1;
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="hello";
System.out.println(Reverse(str));
		
		
	}
	}
	
	
	
