package Sorting;

public class sortingPosAndNeg {
	public static void sort3(int arr[])
	{
		int index=0;
		for(int k=0;k<arr.length;k++)
		{
			if(arr[k]>0)
			{
				int temp=arr[index];
				arr[index]=arr[k];
				arr[k]=temp;
				index++;
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {3,5,-1,-8,4,9};
sort3(arr);
for(int i=0;i<arr.length;i++)
{
	System.out.print(arr[i]+" ");
}
	}

}
