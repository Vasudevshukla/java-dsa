package lecture;
import java.util.*;
public class MAINN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int ans=0;
int placevalue=1;
while(n!=0)
{
	int lastdigit=n%10;
	if(lastdigit==0)
	{
		lastdigit=7;
	}
	 ans = lastdigit*placevalue+ans;
	 placevalue=placevalue*10;
	n=n/10;
}
System.out.println(ans);

}
}