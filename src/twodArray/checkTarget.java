package twodArray;

public class checkTarget {
	
	public static boolean tar(int arr[][],int target)
	{
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
				if(arr[i][j]==target)
				{
					return true;
				}
			}
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3,4},{3,4,6,4},{2,3,4,5}};
		int target=6;
		System.out.println(tar(arr,target));
		

	}

}
