package mathsrealtedproblems;

import java.util.Scanner;

public class rootn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int root=(int)Math.sqrt(n);
		for(int i=1;i<=root;i++)
		{
			if(n%i==0)
			{
				System.out.println(i);
				System.out.println(n/i);
			}
		}
	}

}
