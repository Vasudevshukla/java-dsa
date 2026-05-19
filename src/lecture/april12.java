package lecture;
import java.util.*;
public class april12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s=new Scanner(System.in);
		int sum=0;
System.out.println("enter the size of array");
int n=s.nextInt();
System.out.println("input elements of array");
int arr[]=new int[n];
for(int i=0;i<=n-1;i++)
{
	arr[i]=s.nextInt();
}
for(int i=0;i<=n-1;i++)
{
	sum=sum+arr[i];
}
System.out.println("the sum of the elents of array is ");

	System.out.print(sum);

	}
}
