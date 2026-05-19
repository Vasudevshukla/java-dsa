package practice;

import java.util.Scanner;

public class testpractice {
public static void input(int arr[]) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int ans=0;
	int placevalue=1;
	while(n!=0)
	{
		int i=n%10;
		n=n/10;
		ans=i*placevalue+ans;
		placevalue*=10;
	}
	System.out.println(ans);
	
	
	
	}


}




