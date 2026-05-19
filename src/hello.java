import java.util.Scanner;

public class hello {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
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