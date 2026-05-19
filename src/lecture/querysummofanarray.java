package lecture;

import java.util.Scanner;

public class querysummofanarray {

	public static int[] getpreffix(int arr[])
	{
		int prefix[]=new int[arr.length];
		prefix[0]=arr[0];
		for(int i=1;i<arr.length;i++)
		{
			prefix[i]=prefix[i-1]+arr[i];
		}
		return prefix;
	}
	
	public static int getsum(int[]prefix,int l,int r)
	{
		if(l==0)
		{
			return prefix[r];
		}
		else
		{
			return prefix[r]-prefix[l-1];
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int arr[]= {1,2,3,4,5,6};
int q=s.nextInt();
int prefix[]=getpreffix(arr);
for(int i=1;i<=q;i++)
	{
	int l=s.nextInt();
	int r=s.nextInt();
	int sum=getsum(prefix,l,r);
	System.out.println(sum);
	}
}

}
