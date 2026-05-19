package lecture;

import java.util.Scanner;

public class fibonaco {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s=new Scanner(System.in);
		int a=0;
		int b=1;
		int n=s.nextInt();
		int i=1;
		int ans=0;
		while(i<=n)
		{
			ans=a;
			int temp=0;
			a=b;
			temp=a+b;
			b=a;
			i++;
		}
		System.out.print(ans);
				
			}

	}


