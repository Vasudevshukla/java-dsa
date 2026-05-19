package ndApproch;

import java.util.Scanner;

public class part2day1 {

	public static int fibo(int n)
	{
		if(n==0)
		{
			return 0;
		}
		int chotaAns1=fibo(n-1);
		int chotaAns2=fibo(n-2);
		int meraAns=chotaAns1+chotaAns2;
		return meraAns;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		int n=s.nextInt();
		int i=1;
		int sum=0;
		while(n!=i)
		{
			sum=sum+i;
			i++;
		}
		System.out.println(sum);
		

	}

}
