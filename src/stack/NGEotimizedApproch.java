package stack;

import java.util.Stack;

public class NGEotimizedApproch {

	
	public static int[] nge(int arr[])
	{
		Stack<Integer> stk=new Stack<>();
		int result[]=new int[arr.length];
		for(int i=arr.length-2;i>=0;i--)
		{
			while( stk.size()!=0 && arr[i]>stk.peek())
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
			stk.push(arr[i]);
			
		}
		
		return result;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {9,3,10,4,2,3,5,7};
		int result[]=nge(arr);
		for(int x:result)
		{
			System.out.print(x+" ");
		}
	}

}
