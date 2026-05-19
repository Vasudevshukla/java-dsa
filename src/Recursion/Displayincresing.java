package Recursion;

public class Displayincresing {

	public static void display(int n)
	{
		if(n==1)
		{
			System.out.println(1);
			return;
		}
		
		System.out.println(n);
		display(n-1);
		
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int n=5;
display(n);
	}

}
