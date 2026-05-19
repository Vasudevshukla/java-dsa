package mathsrealtedproblems;

import java.util.Scanner;

public class oddevencar {

	public static boolean willdrive(long n)
	{
		long evensum=0;
		long oddsum=0;
		while(n!=0)
		{
			if((n%10)%2==0)
			{
				evensum=evensum+n%10;
				n=n/10;
			}
			else
			{
				oddsum= oddsum +n%10;
				n=n/10;
			}
		}
		if(evensum%4==0 || oddsum%3==0 )
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
long n=s.nextLong();
long N1=s.nextLong();
long N2=s.nextLong();
System.out.println(willdrive(N1));
System.out.println(willdrive(N2));



	}

}
