package Recursion;

public class Arraysum2Recursion {

	
	public static int sum(int arr[],int i)
	{
		if(i==0)//if(i==arr.lenght) (it is negative base case return 0;
			
		{
			return arr[0];
		}
		
		
		
		int chotaAns=sum(arr,i-1);
		int meraAns=chotaAns+arr[i];
		return meraAns;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,2,3,4,5};
System.out.println(sum(arr,arr.length-1));
	}

}
