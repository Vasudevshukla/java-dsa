package lecture;
import java.util.*;
public class sunday23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int evensum=0;
int oddsum=0;
int i=0;
while(n>0)
{
	i=n%10;
	if(i%2==0)
	{
		evensum+=i;
	}
	else
	{
		oddsum+=i;
	}
	n=n/10;

}
System.out.println("the even sum"+evensum);
System.out.println(oddsum);
	}

}
