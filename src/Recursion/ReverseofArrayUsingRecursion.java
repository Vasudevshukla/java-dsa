package Recursion;

public class ReverseofArrayUsingRecursion {
	
	public static void reverse(int arr[],int i ,int j)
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
		int arr[]= {1,2,3,4,5,3,4,34,5345,435,4,6,45};
		int i=0;
		int j=arr.length-1;
		reverse(arr,i,j);
	for(int i1=0;i1<arr.length;i1++)
	{
		System.out.println(arr[i1]);
	}
	}

}
