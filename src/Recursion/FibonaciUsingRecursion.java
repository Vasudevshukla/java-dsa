package Recursion;

public class FibonaciUsingRecursion {

	
	public static long fibo(int n)
	{
		
		if(n==0 || n==1)
		{
			return n;
		}
		
		
		
		
		
		
		long chotaAsn1=fibo(n-1);
		long chotaAns2=fibo(n-2);
		long meraAns=chotaAsn1+chotaAns2;
		return meraAns;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(fibo(100));
	}

}
