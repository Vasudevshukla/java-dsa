package ARRAYS;

import java.util.Scanner;

public class QuerriesProblemm {
	
	
	public static int[] getsum1(int arr[])
	{
		int prefix[]= new int[arr.length];
		prefix[0]=arr[0];
		for(int i=1;i<arr.length;i++)
		{
			prefix[i]=arr[i]+prefix[i-1];
		}
		return prefix;
		
	}
	public static int getsum(int prefix[],int l,int r)
	{
		
		if(l == 0)
		{
			return prefix[r];
		}
		else
		{
		 return prefix[r]-prefix[l];
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int q=s.nextInt();
int arr[]= {1,2,3,4,5};
int prefix[]= getsum1(arr);
for(int i=1;i<=q;i++)
{
	int l=s.nextInt();
	int r=s.nextInt();
	int sum=getsum(prefix,l,r);
	System.out.println(sum);
}
	}

}
