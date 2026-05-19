package Sorting;

public class minimumValueIndex {

	public static  int minindex(int arr[],int l,int r)
	{
		int min=arr[l];
		int index=l;
		for(int i=l+1;i<r;i++)
		{
			if(min<arr[i])
			{
				continue;
			}
			else
			{
				min=arr[i];
				index=i; 
			}
		}
			return index;
					}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {3,5,4,2,7,9};
		System.out.println(minindex(arr,0,2));
	}
}


