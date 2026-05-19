package mathsrealtedproblems;

import java.util.Scanner;

public class checkWheterAmstrongNumber {

	public static int count(int n)
	{
		int count=0;
		while(n!=0)
		{
			n=n/10;
			count++;
		}
		return count;
	}
	
	public static int power(int b,int e)
	{
		int result=1;
		for(int i=1;i<=e;i++)
		{
			result=result*b;
		}
		return result;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s= new Scanner(System.in);
int n=s.nextInt();
int number=n;
int count1=count(n);
int i=1;
int ans=0;
while(i<=count1)
{
	int lastdigit=n%10;
	n=n/10;
	ans=ans+power(lastdigit,count1);
	i++;
}
if(ans==number)
{
	System.out.println("armstrong");
}
	}

}
