package dp;

public class class1 {

	public static int fibo(int n)
	{
		if(n==1)
		{
			return 1;
		}
		if(n==0)
		{
			return 0;
		}
		int chotaAns1=fibo(n-1);
		int chotaAns2=fibo(n-2);
		int meraAns=chotaAns1+chotaAns2;
		return meraAns;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int n=5;
		System.out.println(fibo(n));
	}

}
