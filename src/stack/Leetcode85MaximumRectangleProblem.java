package stack;

import java.util.Stack;

public class Leetcode85MaximumRectangleProblem {
	public  static int[] ngeleft(int arr[])
	{
		int result[]=new int[arr.length];
		Stack<Integer> stk= new Stack<>();
		for(int i=0;i<arr.length;i++)
		{
			while(stk.size()!=0&&arr[stk.peek()]>=arr[i])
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
	
	
	public  static int[] ngeright(int arr[])
	{
		int result[]=new int[arr.length];
		Stack<Integer> stk= new Stack<>();
		for(int i=arr.length-1;i>=0;i--)
		{
			while(stk.size()!=0&&arr[stk.peek()]>=arr[i])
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
	
	public static int histogram(int arr[]) 
	{
		
		int left[]=ngeleft(arr);
		int right[]=ngeright(arr);
		int maxArea=0;
		for(int i=0;i<arr.length;i++)
		{
			int width=right[i]-left[i]-1;
			int area=arr[i]*width;
			if(area>maxArea)
			{
				maxArea=area;
			}
		}
		return maxArea;
	}

	public static void main(String[] args) {
		
		
		char arr[][]= {
			    {'1','0','1','0','0'},
			    {'1','0','1','1','1'},
			    {'1','1','1','1','1'},
			    {'1','0','0','1','0'}
			};
		int height[][]=new int[arr.length][arr[0].length];
		for(int i=0;i<=0;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
				if(arr[i][j]=='1')
				{
					height[i][j]=1;
				}
			}
		}
		
		
		for(int j=0;j<arr[0].length;j++)
		{
			for(int i=1;i<arr.length;i++)
			{
				if(arr[i][j]=='1')
				{
					height[i][j]=height[i-1][j]+1;
					
				}
			}
		}
		
		
		int maxArea=0;
		
		for(int i=0;i<height.length;i++)
		{
			int area=histogram(height[i]);
			if(area>maxArea)
			{
				maxArea=area;
			}
		}
		System.out.println(maxArea);
		
		
	}

}
