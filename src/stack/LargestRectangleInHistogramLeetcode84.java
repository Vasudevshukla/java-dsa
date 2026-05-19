package stack;

import java.util.Stack;

public class LargestRectangleInHistogramLeetcode84 {

	
	public static int[] ngeleft(int arr[])
	{
		Stack<Integer> stk=new Stack<>();
		int result[]= new int[arr.length];
		for(int i=0;i<arr.length;i++)
		{
			while(stk.size()!=0 && arr[stk.peek()]>arr[i])
			{
				stk.pop();
			}
			if(stk.size()==0)
			{
				result[i]=-1;
			}
			else
			{
				result[i]=stk.peek();
			}
			stk.push(i);
		}
		return result;
	}
	public static int[] ngeright(int arr[])
	{
		Stack<Integer> stk=new Stack<>();
		int result[]=new int[arr.length];
		for(int i=arr.length-1;i>=0;i--)
		{
			while(stk.size()!=0 && arr[stk.peek()]>arr[i])
			{
				stk.pop();
			}
			if(stk.size()==0)
			{
				result[i]=arr.length;
			}
			else
			{
				result[i]=stk.peek();
			}
			stk.push(i);
			
		}
		return result;
	}
	public static void main(String[] args) {
		
		
		int arr[]= {2,1,5,6,2,3};
		int leftSmallestIndex[]=ngeleft(arr);
		int rightSmallestIndex[]=ngeright(arr);
		int maxArea=0;
		for(int i=0;i<arr.length;i++)
		{
			int width=rightSmallestIndex[i]-leftSmallestIndex[i]-1;
			int area=arr[i]*width;
			if(area>maxArea)
			{
				maxArea=area;
			}
		}
		System.out.println(maxArea);
		
		
		

	}

}
