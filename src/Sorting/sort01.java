package Sorting;

public class sort01 {
	
	
	public static void sort3(int arr[])
	{
		int index=0;
		for(int k=0;k<arr.length;k++)
		{
			if(arr[k]==0)
			{
				int temp=arr[index];
				arr[index]=0;
				arr[k]=temp;
				index++;
			}
		}
	}

	public static int[] sort2(int arr[])
	{
		int nums[]=new int[arr.length];
		int j=arr.length-1;
		int i=0;
		for(int k=0;k<arr.length;k++)
		{
			if(arr[k]==0)
			{
				nums[i]=0;
				i++;
			}
			else
			{
				nums[j]=1;
				j--;
			}
		}
		return nums;
	}
	public static void sort(int arr[])
	{
		int count0=0;
		int count1=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==0)
			{
				count0++;
			}
			else
				count1++;
		}
		for(int i=0;i<arr.length;i++)
		{
			if(i<count0)
				arr[i]=0;
			else
				arr[i]=1;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,0,1,1,1,0,0};

sort3(arr);
for(int i=0;i<arr.length;i++)
{
	System.out.print(arr[i]+" ");
}

	}

}
