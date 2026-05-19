package Recursion;

public class printingArrayusingrecursion {

	public static void print(int arr[],int i)
	{
		if(i==-1)
		{
			return ;
		}
		
		System.out.print(arr[i]);
		print(arr,i-1);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {1,2,3,4,5};
		print(arr,arr.length-1);
	}

}


//i=0,basecase i==arr.length;