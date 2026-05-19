package practice;

import java.util.Scanner;

public class revise {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
int n= s.nextInt();
int row=1;
int nst=5;
while(n<=row)
{
	int i=1;
	while(i<=nst)
	{
		System.out.print("*");
		i++;
	}
	row++;
}
		
}
}
