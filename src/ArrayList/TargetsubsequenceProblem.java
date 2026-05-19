package ArrayList;

import java.util.ArrayList;

public class TargetsubsequenceProblem {

	
	public static void subseq(int arr[],int i,int sum,int target, ArrayList<Integer> ans)
	{
		
		if(sum>target)
		{
			
			return;
		}

		
		if(i==arr.length)
		{
			System.out.println(ans);
			return;
		}
		
		ans.add(arr[i]);
		subseq( arr,i+1,sum+arr[i], target,ans);
		
		ans.remove(ans.size()-1);
		subseq( arr,i+1,sum, target,ans);
		
		
		
		
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {1,2,3,4,5,6};
		int i=0;
		int target=7;
		int sum=0;
		ArrayList<Integer> ans=new ArrayList<>();
		subseq(arr,i,sum,target,ans);
	}

}
