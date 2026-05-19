package twodArray;

public class ZigZagPrinting {
	
	
	
	public static void display2(int arr[][])
	{
		for(int j=0;j<arr[0].length;j++)
		{
			if(j%2==0)
			{
				for(int i=0;i<arr.length;i++)
				{
					System.out.print(arr[i][j]+" ");
				}
					
						
			}
			else
			{
				for(int i=arr.length-1;i>=0;i--)
				{
					System.out.print(arr[i][j]+" ");
				}
						
			
			}
			
			
		
		System.out.println();
		}
	
	}
	public static void display(int arr[][])
	{
		for(int i=0;i<arr.length;i++)
		{
			if(i%2==0)
			{
				for(int j=0;j<arr[0].length;j++)
				{
					System.out.print(arr[i][j]+" ");
				}
					
						
			}
			else
			{
				for(int j=arr[i].length-1;j>=0;j--)
				{
					System.out.print(arr[i][j]+" ");
				}
						
			
			}
			System.out.println();
			
		
		System.out.println();
		}
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int nums[][]= {{1, 2, 3},
			    {4, 5, 6}};
		display2(nums);
	}

}
