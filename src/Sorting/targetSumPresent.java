package Sorting;

import java.util.Arrays;

public class targetSumPresent {

	public static boolean ispairexist(int arr[],int target)
	{
		Arrays.sort(arr);
		int i=0;
		int j=arr.length-1;
		while(i<j)
		{
			int sum=arr[i]+arr[j];
			if(sum<target)
			{
				i++;
			}
			else if(target<sum)
			{
				j--;
			}
			else
			{
				return true;
			}
		}
		return false;
	}
	
	public static boolean ispresent(int arr[],int target)
	{
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(target==(arr[i]+arr[j]))
				{
					return true;
				}
			}
		}
		return false;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {5,3,1,6,3,9};
		int target=6;
		System.out.println(ispairexist(arr,target));
		
		
		
 
	}

}
