package lecture;

import java.util.Scanner;

public class reversingthearray {
	
	public static void reverseinrange(int arr[],int l,int r)
	{
		int i=l;
		int j=r;
		while(i<=j)
		{
			int tem=arr[i];
			 arr[i]=arr[j];
			 arr[j] = tem;
			i++;
			j--;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int k=s.nextInt();
	    int arr[]= {1,2,3,4,5};
		int n=arr.length;
		if(k>n)
		{
			k=k%n;
		}
		reverseinrange(arr,0,n-1);
		reverseinrange(arr,0,k-1);
		reverseinrange(arr,k,n-1);
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]);
		}
	}

}
