package ARRAYS;

import java.util.Scanner;

public class sortethezerosadnd1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=s.nextInt();
		}
		int nums[]=new int[arr.length];
		int count0=0;
		for(int i=0;i<arr.length;i++)
		{
			
			if(arr[i]==0)
			{
				count0++;
			}
			
		}
		System.out.println(count0);
		
		for(int i=count0;i<arr.length;i++)
		{
			nums[i]=1;
		}
		

		for(int i=0;i<nums.length;i++)
		{
			System.out.print(nums[i]);
		}
	}
	

}
