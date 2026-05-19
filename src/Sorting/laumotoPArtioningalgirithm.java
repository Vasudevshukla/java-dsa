package Sorting;

public class laumotoPArtioningalgirithm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]={3,10,5,3,6,7,8};
int pivot=6;
int index=0;
for(int i=0;i<arr.length;i++)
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
for(int i=0;i<arr.length;i++)
{
	System.out.print(arr[i]+" ");
}



	}

}
