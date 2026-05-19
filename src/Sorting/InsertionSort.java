package Sorting;

public class InsertionSort {

	
	public static void insertionsort(int arr[],int i,int temp)
	{
		while(i>=0 && arr[i]>temp)
		{
			arr[i+1]=arr[i];
			i--;
		}
		arr[i+1]=temp;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,6,9,3,7};
		for(int i=0;i<arr.length-1;i++)
		{
			insertionsort(arr, i,arr[i+1]);
		}
		for(int i:arr)
		{
			System.out.print(i+" ");
		}
	}

}
