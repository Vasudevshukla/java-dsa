package ARRAYS;

public class PivotIndex2ndApproch {
		

		public static void main(String[] args) {
			// TODO Auto-generated method stub

			int arr[]= {1,3,7,6,5,6};
			int n=arr.length;
			int leftsum[]=new int[n];
			leftsum[0]=0;
			int totalsum=0;
			for(int i=0;i<n;i++)
			{
				totalsum+=arr[i];
			}
			for(int i=1;i<n;i++)
			{
				leftsum[i]=arr[i-1]+leftsum[i-1];
			}
			for(int i=0;i<n;i++)
			{
				int rightsum=totalsum-leftsum[i];
				if(leftsum[i]==rightsum)
				{
					System.out.println(i);
				}
			}
			
			
			
			
			
		}
}



