package Recursion;

public class FibonaciUsingRefcursion {

	

		public static int fibo(int n)
		{
			if(n==0)
			{
				return 0;
			}
			else if(n==1)
			{
				return 1;
			}
			
			int f1=fibo(n-1)+fibo(n-2);
			return f1;
		}
		public static void main(String[] args) {
			// TODO Auto-generated method stub

			System.out.println(fibo(5));
			
		}

	}


	