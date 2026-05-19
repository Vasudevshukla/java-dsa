package stack;

import java.util.Stack;

public class pattern132 {
	/*
	The idea of this solution is to identify the 132 pattern by fixing the middle element
	('3') and checking whether a valid smaller element ('1') exists on its left and a
	middle-valued element ('2') exists on its right. The array leftmin is used to store,
	for each index, the smallest value seen so far on the left, which acts as the possible
	'1'. The array is then scanned from right to left so that each element can act as the
	possible '3'. A stack is used to keep candidates for '2' from the right side. While
	processing an index, all stack values less than or equal to leftmin are discarded since
	they cannot be part of a valid pattern. If a remaining stack value lies strictly between
	leftmin and the current element, the required 132 pattern is found.
	*/
	
	
	public static boolean pattern132part2(int arr[])
	{
		int leftmin[]=new int[arr.length];
		  leftmin[0]=arr[0];
		  
		 for(int i=1;i<arr.length;i++)
		 {
			 if(arr[i]<leftmin[i-1])
			 {
				 
				 leftmin[i]=arr[i];
			 }
			 else
			 {
				 leftmin[i]=leftmin[i-1];
			 }
		}
		 Stack<Integer> stk= new Stack<>();
		 for(int j=arr.length-1;j>=0;j--)
		 {
			 
			 while(stk.size()!=0 && leftmin[j]>stk.peek())
			 {
				 stk.pop();
			 }
			 if(stk.size()!=0 && stk.peek()<arr[j])
			 { 
				return true;	 
			 }
			 
			 
			 stk.push(arr[j]);
	}
		 return false;
	}
	
	public static boolean pattern132(int arr[])
	{
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				for(int k=j+1;k<arr.length;k++)
				{
					if(arr[i]<arr[k] && arr[k]<arr[j])
					{
						return true;
					}
				}
			}
		}
		return false;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,0,1,-4,-3};
		
		
		System.out.println(pattern132part2(arr));
	

	}

}
