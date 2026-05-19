package stack;

import java.util.Stack;

public class greatestIntegerInArray {

	
	public static int greatesIntegerOnright(Stack<Integer> stk,int i)
	{
		
			while(stk.size()!=0)
			{
				 int popedvalue=stk.pop();
			     if(popedvalue>i)
			    {
			    	 stk.push(popedvalue);
			    	 stk.push(i);
				  return popedvalue;
			    }
		   }
			
		stk.push(i);
		
		return -1;
		}
		

	
	public static void main(String[] args) {
		
		int arr[]= {9,3,10,4,2,3,5,7};
		Stack<Integer> stk=new Stack<>();
		for(int i=arr.length-1;i>=0;i--)
		{
		System.out.print(greatesIntegerOnright(stk,arr[i])+" ");
		}
		

	}

}
