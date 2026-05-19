package mathsrealtedproblems;

import java.util.Scanner;

public class isArmstrong {
public static long count(long n)
{
	long count=0;
	while(n!=0)
	{
		count++;
		n=n/10;
	}
	return count;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
long n=s.nextLong();
long count=count(n);
long ans=0;
long orignal=n;
while(n!=0)
{
	long placevalue=1;
	long lastdigit=(long)Math.pow(n%10,count);
	ans=lastdigit*placevalue+ans;
	placevalue=placevalue*10;
	n=n/10;
}
if(orignal==ans)
{
	System.out.println(true);
}
else
{
	System.out.println(false);
}
	}

}
