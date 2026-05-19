package Recursion;

public class NbitcodebyRecursion {
	
	
	public static void bit(int n,String ans)
	{
		if(n==0)
		{
			System.out.println(ans);
			return;
		}
		
		
		
		
		bit(n-1,ans+"0");
		bit(n-1,ans+"1");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
bit(3,"");
	}

}
