package mathsrealtedproblems;

import java.util.Scanner;

public class AnyNumberSystemToAny {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int base=s.nextInt();
		int desti=s.nextInt();
		int n=s.nextInt();
		int ans=0;
		int ans2=0;
		int placevalue=1;
		int placevalue2=1;
		while(n!=0)
		{
			int lastdigit=n%10;
			n=n/10;
			ans=lastdigit*placevalue+ans;
			placevalue*=base;
		}
		
		while(ans!=0)
		{
			int lastdigit=ans%desti;
			ans=ans/desti;
			ans2=lastdigit*placevalue2+ans2;
			placevalue2*=10;
		}
		System.out.println(ans2);
		    }
		}
	