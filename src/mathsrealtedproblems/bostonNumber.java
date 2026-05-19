package mathsrealtedproblems;

import java.util.Scanner;

public class bostonNumber {

	
	public static int sumOfprimefactors(int n)
	{

		int sum=0;
		while(n>1)
		{

			for(int i=2;i<=n;i++)
			{
				if(n%i==0)
				{
					if(i>9)
					{
						sum=sum+sumOfdigits(i);
					}
					else
						sum=sum+i;
					n=n/i;
					break;
				}
			}
		}

		return sum;
	}
	public static int sumOfdigits(int n)
	{
		int ans=0;
		while(n!=0)
			
		{
			ans+=n%10;
			n/=10;
		}
		return ans;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int n=20;
		int sum1=sumOfdigits(n);
		int sum2=sumOfprimefactors(n);
		if(sum1==sum2)
		{
			System.out.println("1");
		}
		else
			System.out.println("0");
	


	}

}
