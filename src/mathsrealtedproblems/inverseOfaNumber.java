package mathsrealtedproblems;

import java.util.Scanner;

public class inverseOfaNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int ans=0;
		int placevalue=1;
		while(n!=0)
		{
			int lastdigit=n%10;
			ans=ans+(placevalue*(int)(Math.pow(10,lastdigit-1)));
			placevalue++;
			n=n/10;
		}
		System.out.println(ans);
		
		
		
		

	}

}
