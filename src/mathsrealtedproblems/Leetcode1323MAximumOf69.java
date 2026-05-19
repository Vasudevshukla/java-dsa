package mathsrealtedproblems;

import java.util.Scanner;


public class Leetcode1323MAximumOf69 {

	public static int reverse(int n)
	{
		int result=0;
		while(n!=0)
		{
			int lastdigit=n%10;
			result=result*10+lastdigit;
			n=n/10;
		}
		
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int result=reverse(n);
		int ans=0;
		boolean changed=false;
		while(result!=0)
		{
			
			int lastdigit=result%10;
			if(lastdigit==6 && !changed )
			{
				lastdigit=9;
				changed=true;
			}
			ans=ans*10+lastdigit;
			result=result/10;
		}
		
		System.out.println(ans);
	}

}
