
//3354. Make Array Elements Equal to Zero
//Attempted
//Easy
//Topics
//premium lock icon
//Companies
//Hint
//You are given an integer array nums.
//
//Start by selecting a starting position curr such that nums[curr] == 0, and choose a movement direction of either left or right.
//
//After that, you repeat the following process:
//
//If curr is out of the range [0, n - 1], this process ends.
//If nums[curr] == 0, move in the current direction by incrementing curr if you are moving right, or decrementing curr if you are moving left.
//Else if nums[curr] > 0:
//Decrement nums[curr] by 1.
//Reverse your movement direction (left becomes right and vice versa).
//Take a step in your new direction.
//A selection of the initial position curr and movement direction is considered valid if every element in nums becomes 0 by the end of the process.
//
//Return the number of possible valid selections.
package ndApproch;

public class day6 {
	
	public static int  leftsum(int arr[],int n)
	{
		int ans=0;
		for(int i=0;i<=n;i++)
		{
			ans=ans+arr[i];
		}
		return ans;
	}
	public static int  rightsum(int arr[],int l)
	{
		int ans=0;
		for(int i=l;i<arr.length;i++)
		{
			ans=ans+arr[i];
		}
		return ans;
	}
	

	public static void main(String[] args) {
		int ans=0;
		int arr[]={1,0,2,0,3};
		for(int i=1;i<arr.length-1;i++)
		{
			if(arr[i]==0)
			{
				int leftsum=leftsum(arr,i-1);
				int rightsum=rightsum(arr,i+1);
				if(leftsum==rightsum)
				{
					ans+=2;
				}
				else if(leftsum-rightsum == 1)
				{
					ans+=1;
				}
				else if(rightsum-leftsum==1)
				{
					ans+=1;
				}



			}
		}
		System.out.println(ans);

	
	}

}
