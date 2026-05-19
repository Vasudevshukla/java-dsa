package Recursion;

public class Arraysum1Stapprochusingrecursion {
	
	// age se problem ko tod rhe ha
	
	
	public static int sum(int arr[])
	{
		
		if(arr.length==1)
		{
			return arr[0];
		}
		int chotaAray[]=new int[arr.length-1];
		for(int i=0;i<arr.length-1;i++)
		{
			chotaAray[i]=arr[i];
		}
		
		
		int ChotaAns=sum(chotaAray);
		int meraAns=ChotaAns+arr[arr.length-1];
		return meraAns;		
	
	
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,2,3,4,5};
System.out.println(sum(arr));
		
	}

}
