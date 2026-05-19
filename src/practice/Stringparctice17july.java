package practice;

import java.util.Scanner;

public class Stringparctice17july {
	public static void reverse(int arr[],int i,int j)
	{
		if(i>j)
		{
			return ;
		}
		
		
		reverse(arr,i+1,j-1);
		int temp=arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
		
		
		
	}

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int arr[]= {1,2,3,4,3,45,45,4,54,5,45,4,54,5,45,4,5,454,5,45,45,4,54,};
		int i=0;
		int j=arr.length-1;
	
		reverse(arr,i,j);
		for(int j1=0;j1<arr.length;j1++)
		{
			System.out.print(arr[j1]+" ");
		}
		





}
}