package practice;

import java.util.Scanner;

public class july18 {

	public static void subseq(String str,String ans)
	{
		if(str.length()==0)
		{
			System.out.println(ans);
			return;
		}
	
		
		
		char ch=str.charAt(0);
		String chotaString=str.substring(1);
		subseq(chotaString,ans+ch);
		subseq(chotaString,ans);


		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s=new Scanner(System.in);
		String str= new String(s.nextLine());
		subseq(str,"");
		
		
					}

}
