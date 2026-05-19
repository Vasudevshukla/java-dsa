package Recursion;

public class SortingUsingRecursion {

	public static void sort(int arr[],int i)
	{
		if(i==arr.length)
		{
			return;
		}
		
	
		      sort(arr,i+1);
		      for(int j=i;j<arr.length-1;j++)
		      {
		    	  if(arr[j]>arr[j+1])
		    	  {
		    		  int temp=arr[j+1];
		    		  arr[j+1]=arr[j];
		    		  arr[j]=temp;
		    	  }
		      }
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,3,4,54,53,24,};
		int i=0;
		sort(arr,i);
		for(int j=0;j<arr.length;j++)
		{
			System.out.print(arr[j]+" ");
		}

	}

}
