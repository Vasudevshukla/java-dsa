package lecture;

import java.util.Scanner;

public class selectionsorALGORITHM {


	public static int getminindex(int arr[],int l,int r)
	{
		int small=arr[l];
		int index=l;
		for(int i=l+1;i<=r;i++)

		{
			if(arr[i]<small)
			{
				small=arr[i];
				index=i;
			}
		}
		return index;
	}
	
	public static int[] selectionsort(int arr[])
	{
       int n=arr.length;
		for(int i=0;i<n-1;i++)
		{
			int minindex=getminindex(arr,i,n-1);
			int temp=arr[i];
			arr[i]=arr[minindex];
			arr[minindex]=temp;
		}
		return arr;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stud
		
		int arr[]= {12,3,344,55,5666767,67,87};
		int ans[]=selectionsort(arr);
		for(int i=0;i<ans.length;i++)
		{
			System.out.print(ans[i]+" ");
		}
	}

}
