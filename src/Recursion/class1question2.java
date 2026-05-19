package Recursion;

import java.util.Scanner;

public class class1question2 {

	public static int sum(int n)
	{
		if(n==0)
		{
			return 0;
		}
		int chotaAns=sum(n-1);
		int meraAns=chotaAns+n;
		return meraAns;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
int n=s.nextInt();
System.out.println(sum(n));
	}

}
