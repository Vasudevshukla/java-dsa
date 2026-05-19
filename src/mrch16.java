import java.util.Scanner;

public class mrch16 {
	
	
	public static void input(int arr[])
	{
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER THE ELEMENTS OF THE ARRAYS ");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=s.nextInt();
		}

	}
	public static void display(int arr[])
	{
		System.out.println("we are diplaing th array ");
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+",");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("entr the size of the array");
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
			int arr[]=new int[n];
			input(arr);
			display(arr);
}
}
