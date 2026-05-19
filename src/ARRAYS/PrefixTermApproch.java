package ARRAYS;

public class PrefixTermApproch {
	public static int[] prefixterm(int nums[])
	{
		int arr[]= new int[nums.length];
		arr[0]=nums[0];// perfic term techinque doestnt work for 0th index
		for(int i=1;i<nums.length;i++)
		{
			arr[i]=nums[i]+arr[i-1];
		}
		return arr;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,2,3,4,5};
int nums[]=arr;
int ans[]=prefixterm(nums);//here we were returing the address of the new array which was made in the funtion;
for(int i=0;i<arr.length;i++)
{
	System.out.print(","+ans[i]);
}

}

}
