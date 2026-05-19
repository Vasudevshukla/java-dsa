package lecture;
import java.util.*;
public class April13 {
public static  void input(int arr[] )
{
	Scanner s=new Scanner(System.in);
	for(int i=0;i<arr.length;i++)
	{
		arr[i]=s.nextInt();
	}
}
public static void print(int arr[])
{
	for(int i=0;i<arr.length;i++)
	{
		System.out.print(arr[i]);
	}
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
	int n=s.nextInt();	
 int arr[]=new int[n];
 input(arr);
 print(arr);
	}

}
