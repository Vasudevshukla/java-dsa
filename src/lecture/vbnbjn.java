package lecture;
import java.util.*;
public class vbnbjn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int ans=0;
int placevalue=1;
while(n>0)
{
	int rem=n%2;
	ans=rem*placevalue+ans;
	placevalue*=10;
	n=n/2;
}
System.out.println(ans);
	}

}
