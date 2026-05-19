package Sorting;

import java.util.Scanner;

public class Bubblesort1StApporch {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	public static void bubblesort(int arr[])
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
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,2,3,5,4,23,4,34,4,24,24,42};
bubblesort(arr);
for(int i=0;i<arr.length;i++)
{
	System.out.print(arr[i]+" ");
}
	}

}
