package ndApproch;

import java.util.Arrays;
import java.util.Scanner;

public class Issortedornot {
	
Scanner s= new Scanner(System.in);


    public  static int minmumIndex(int arr[])
    {
    	int min=arr[0];
    	int minIndex=0;
    	for(int i=0;i<arr.length-1;i++)
    	{
    		
    		if(arr[i+1]<min)
    		{
    			min=arr[i+1];
    			minIndex=i+1;
    		}
    	}
    	return minIndex;
    }
	
	public static int choclate(int arr[])
	{
		Scanner s= new Scanner(System.in);
		
		int m=s.nextInt();
		int minAns[]=new int[arr.length-m+1];
		
		Arrays.sort(arr);
		int i=0;
		int j=m-1;
		while(j<arr.length)
		{
			minAns[i]=arr[j]-arr[i];
			i++;
			j++;
		}
		Arrays.sort(minAns);
		return minAns[0];
		
		
	}
	public static void bubbleSort(int arr[])
	{
		for(int round=1;round<=arr.length-1;round++)
		{
			for(int i=0;i<arr.length-round;i++)
			{
				if(arr[i]>arr[i+1])
				{
					int temp=arr[i];
					arr[i]=arr[i+1];
					arr[i+1]=temp;
				}
			}
		}
	}
	public static boolean issorted(int arr[])
	{
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]>arr[i+1])
			{
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int arr[]= {3,4,6,8,5,9};
//		bubbleSort( arr);
//		for(int i=0;i<arr.length;i++)
//			
//		{
//			System.out.print(arr[i]+" ");
//			
//		}
		System.out.println(minmumIndex(arr));
	}

}
