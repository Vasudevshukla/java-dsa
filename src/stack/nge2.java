package stack;

import java.util.Stack;

public class nge2 {
	
	

    public  static int[] ngeright(int arr[])
    {
        Stack<Integer> stk=new Stack<>();
        Stack<Integer> stk1=new Stack<>();
		
        int result[]= new int[arr.length];
        for(int i=arr.length-1;i>=0;i--)
        {
            while(stk.size()!=0 && stk.peek()<arr[i])
            {
                stk.pop();
            }
            if(stk.size()==0)
            {
            	
            	int max=arr[i];
            	for(int j=0;j<i;j++)
            	{
            		if(arr[j]>max)
            		{
            			max=arr[j];
            		}
            	}
            	if(max>arr[i])
            	{
            		result[i]=max;
            	}
            	else
            	{
            		result[i]=-1;
            	}
            	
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
		
		int arr[]= {5,4,3,2,1};
		 int right[]=ngeright(arr);
	       
	        for(int x:right)
	        {
	        	System.out.print(x+" ");
	        }
       }	    

	}


