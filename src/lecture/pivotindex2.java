package lecture;

import java.util.Scanner;

public class pivotindex2 {
public static int[] pivotindex2(int arr[])
{
	int n=arr.length;
	int ans[]=new int[n];
	int ls[]=new int[n];
	int rs[]=new int[n];
	ls[0]=1;
	rs[n-1]=1;
	for(int i=1;i<n;i++)
	{
		ls[i]=ls[i-1]*arr[i-1];
	}
	for(int i=n-2;i>=0;i--)
	{
		rs[i]=rs[i+1]*arr[i+1];
	}
	for(int i=0;i<n;i++)
	{
		ans[i]=ls[i]*rs[i];
	}
	return ans;
}	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int arr[]=new int[n];
	for(int i=0;i<arr.length;i++)
	{
		arr[i]=s.nextInt();
	}
int ans[]=pivotindex2(arr);
for(int i=0;i<arr.length;i++)
{
	System.out.print(ans[i]+" ");
}
	}

}
