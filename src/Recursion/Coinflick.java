package Recursion;

public class Coinflick {

	
	public static void coinflick(int n, String ans)
	{
		
		if(n==0)
		{
			System.out.println(ans);
			return ;
		}
		
		
		coinflick(n-1,ans+"h");
		coinflick(n-1,ans+"t");
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
coinflick(3,"");
	}

}
