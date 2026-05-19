
public class day1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//runing sum
		int arr[]= {1,2,3,4,5};
		int sum[]=new int[arr.length];
		sum[0]=arr[0];
		for(int i=1;i<arr.length;i++)
		{
			sum[i]=sum[i-1]+arr[i];
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(sum[i]+" ");
		}
		
	}

}
