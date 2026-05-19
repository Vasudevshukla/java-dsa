package Recursion;

public class ClimbingStairProblem {
	
	public static void stair(int n,String ans)
	{
	     if(n==0)
		{
			System.out.println(ans);
			return ;
		}
	     else if(n==-1)
	     {
	    	 return ;
	     }
	     
		stair(n-1,ans+"1");
		stair(n-2,ans+"2");
	}

	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
stair(4,"");
	}

}
