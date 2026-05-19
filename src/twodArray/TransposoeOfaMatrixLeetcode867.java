package twodArray;

public class TransposoeOfaMatrixLeetcode867 {

	
	
	
	public static void TransposeInSpuare(int arr[][])
	{
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i;j<arr[0].length;j++)
			{
				int temp=arr[i][j];
				arr[i][j]=arr[j][i];
				arr[j][i]=temp;
			}
		}
	}
	
	
	public static int[] [] transpose(int arr[][])
	{
		 int m=arr.length;
	        int n=arr[0].length;
	        int brr[][]=new int[n][m];
	        for(int i=0;i<m;i++)
	        {
	            for(int j=0;j<n;j++)
	            {
	                
	                    brr[j][i]=arr[i][j];
	                

	            }
	        }
	        return brr;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int nums[][]= {{1,2,3},{4,5,6},{7,8,9}};
		
		
		int arr[][]=transpose(nums);
		for(int i=0;i<arr.length;i++)
		{
		for(int j=0;j<arr[0].length;j++)
			{
				
				System.out.print(arr[i][j]+" ");
			}
		System.out.println();
		}
		}

	}
	


