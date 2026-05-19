package Recursion;

public class PowerofanumberUsingRecursion {

	public static double power(int a,int b)
	{
		
		if(b==0)
		{
			return 1;
		}
		
		
		
		double chotaAns=power(a,b-1);
		double meraAns=chotaAns*a;
		return meraAns;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=5;
		int b=2;
		System.out.println(power(a,b));
	}

}
