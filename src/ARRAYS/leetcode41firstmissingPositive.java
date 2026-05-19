package ARRAYS;

import java.util.Arrays;

public class leetcode41firstmissingPositive {

	public static  int ans(int nums[])
	{
		int j=1;
		for(int i=0;i<nums.length;i++)
        {
            if(j<nums[i])
            {
                return j;
            }
            else
            {
                j++;
            }
        }
        return nums[nums.length-1]+1;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {3,4,-1,1};
		
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==0)
			{
				arr[i]=1;
			}
			else if(arr[i]<0)
			{
				arr[i]=-arr[i];
			}
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]);
		}
		
		Arrays.sort(arr);
		System.out.println();
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]);
		}
		System.out.println();
		System.out.println(ans(arr));
		
	}

}
