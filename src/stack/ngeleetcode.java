package stack;

import java.util.Stack;

public class ngeleetcode {
	
	public static  int[] nge(int arr[])
	{
	    int result[]= new int[arr.length];
	    Stack<Integer> stk= new Stack<>();
	    for(int i=arr.length-1;i>=0;i--)
	    {
	        while(stk.size()!=0 && stk.peek()<arr[i])
	        {
	            stk.pop();
	        }
	        if(stk.size()==0)
	        {
	            result[i]= -1;
	        }
	        else
	        {
	            result[i]= stk.peek();
	        }
	        stk.push(arr[i]);

	    }
	    return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int nums2[]= {1,3,4,2};
		int nums1[]= {4,1,2};
		int result[]=nge(nums2);
		int ans[]= new int[nums1.length];
		for(int i=0;i<nums1.length;i++)
		{
			for(int j=0;j<nums2.length;j++)
			{
				if(nums1[i]==nums2[j])
				{
					ans[i]=result[j];
				}
			}
		}
		
		
		
		
		

	}

}
