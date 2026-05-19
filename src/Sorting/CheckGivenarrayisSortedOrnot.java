package Sorting;

public class CheckGivenarrayisSortedOrnot {

	public static boolean sortedornot(int arr[])
	{
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]>arr[i+1])
			{
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,2,3,4,5};
System.out.println(sortedornot(arr));
	}

}
