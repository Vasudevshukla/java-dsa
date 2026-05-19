package Sorting;

public class selectionsort {
	public static int getminimum(int arr[],int l ,int r)
	{
		int min=arr[l];
		int index=l;
		for(int i=l+1;i<=r;i++)
		{
			if(arr[i]<min)
			{
				min=arr[i];
				index=i;
			}
		}
		return index;
	}
	
	public static void selectionSort(int arr[])
	{
		for(int i=0;i<arr.length-1;i++)
		{
			int minimumIndex=getminimum(arr,i,arr.length-1);
					int temp=arr[i];
					arr[i]=arr[minimumIndex];
					arr[minimumIndex]=temp;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,2,4,5,67,7,83,56};
selectionSort(arr);
for(int i=0;i<arr.length;i++)
	
{
	System.out.print(arr[i]+" ");

}
	}

}

