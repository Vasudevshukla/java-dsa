package Sorting;

public class Qicksort {

	
	
	public static void Quicksort(int arr[],int i)
	{
		
		
		
		
		
	}
	
	public static int part(int arr[])
	{
		int pivot=arr.length-1;
		int index=0;
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]<=pivot)
			{
				int temp=arr[i];
				arr[i]=arr[index];
				arr[index]=temp;
				index++;
			}
			else
			{
				continue;
			}
		}
		return index;
	}
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]=
	}

}
