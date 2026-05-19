package lecture;
import java.util.*;
public class findanumberinarray {

	public static void input(int arr[])
	{
		Scanner s=new Scanner(System.in);
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=s.nextInt();
		}
	}
	public static boolean ispresent(int arr[], int target)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==target)
			{
				return true;
			}
			
		}
		return false;
	}
	public static int ispresent2(int arr[],int target)
	{
		for(int i=-0;i<arr.length;i++)
		{
			if(arr[i]==target)
			{
				return i;
			}
		}
		return -1;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int target=s.nextInt();
int arr[]= new int[n];
input(arr);
 System.out.println(ispresent2(arr,target));
	}

}
