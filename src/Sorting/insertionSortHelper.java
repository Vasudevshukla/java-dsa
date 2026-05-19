package Sorting;

public class insertionSortHelper {

	
	public static void issort(int arr[],int i,int temp )
	{
		while(arr[i]>temp)
		{
			arr[i+1]=arr[i];
			i--;
		}
		arr[i+1]=temp;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {3,5,8,9,6};
		int n=arr.length;
		issort(arr,n-2,arr[n-1]);
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}
		
	}

}
