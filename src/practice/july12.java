package practice;

public class july12 {

	
	public static int sum(int arr[],int i)
	{
		
		if(i==arr.length)
		{
			return 0;
		}
		
		
		int chotaans=sum(arr,i+1);
		int meraAns=chotaans+arr[i];
		return meraAns;
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4,5};
		int i=0;
		System.out.println(sum(arr,i));
	

	}

}
