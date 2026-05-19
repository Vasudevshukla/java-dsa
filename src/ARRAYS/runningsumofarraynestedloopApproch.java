package ARRAYS;

import java.util.Scanner;

public class runningsumofarraynestedloopApproch {
	
	public static int[] runningsumofarray(int nums[])
	{
		int arr[]= new int[nums.length];
		for(int i=0;i<nums.length;i++)
		{
			int sum=0;
			for(int j=0;j<=i;j++)
			{
				sum=sum+nums[j];
			}
			arr[i]=sum;
		}
		
		return arr;
	}

	public static void input(int arr[])
	{
		Scanner s= new Scanner(System.in);
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=s.nextInt();
		}
		
	}
	public static void display(int arr[])
	{
		System.out.println("this is you array ");
		for(int i=0;i<arr.length;i++)
		{
		System.out.print(arr[i]+",");
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s=new Scanner(System.in);
		System.out.println("ENTER THE SIZE OF YOUR ARRAY");
		int n=s.nextInt();
				int arr[]=new int[n];
				input(arr);
				display(arr);
				int nums[]=arr;
				display(runningsumofarray(nums));
				
	}

}
