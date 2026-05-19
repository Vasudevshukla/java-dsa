package mathsrealtedproblems;

import java.util.Scanner;

public class IsprimeEasy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
int n=s.nextInt();

if(n%2==0)
{
	if(n==2)
	{
		System.out.println("prime");
	}
	else
	{
	
	System.out.println("not prime");
	}
}
else
{
	System.out.println("prime");
}
	}

}
