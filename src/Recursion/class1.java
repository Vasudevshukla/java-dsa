package Recursion;

public class class1 {

	public static int fact(int n)
	{
		if(n==0)
		{
			return 1;
		}
		int chotaAns=fact(n-1);
		int meraAns=chotaAns*n;
		return meraAns;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int n=5;
System.out.println(fact(5));
	}

}
