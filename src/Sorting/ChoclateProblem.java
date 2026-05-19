package Sorting;

import java.util.Arrays;

public class ChoclateProblem {

	
	
	public static int sol(int arr[],int m)
	{
		int min=Integer.MAX_VALUE;
		int check=0;
		int i=0;
		int j=m-1;
		while(j<arr.length)
		{
			check=arr[j]-arr[i];
			if(check<min)
			{
				min=check;
			}
			check=0;
			i++;
			j++;
		}
		return min;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= { 7, 3, 2, 4, 9, 12, 56};
		Arrays.sort(arr);
		int m=3;
		
		System.out.println(sol(arr,m));
		
		int minAns[]=new int[arr.length-m+1]; 
		int i=0;
		int j=m-1;
		while(j<arr.length)
		{
			minAns[i]=arr[j]-arr[i];
			i++;
			j++;
			
		}
		Arrays.sort(minAns);
		
//		System.out.println("the minmum diffrence is");
//		System.out.println(minAns[0]);

	}

}
