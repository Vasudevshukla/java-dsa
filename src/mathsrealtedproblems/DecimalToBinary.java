package mathsrealtedproblems;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int ans=0;
int placevalue=1;
while(n!=0)
{
	int rem=n%2;
	n=n/2;
	ans=rem*placevalue+ans;
	placevalue*=10;
}

System.out.print(ans);
	}

}
