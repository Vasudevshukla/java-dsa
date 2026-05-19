package mathsrealtedproblems;

import java.util.Scanner;

public class palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		int orignalnumber=s.nextInt();
		int temp=orignalnumber;
		int plindromenumber=0;
		while(orignalnumber!=0)
		{
			plindromenumber= plindromenumber*10+orignalnumber%10;
			orignalnumber=orignalnumber/10;
		}
		if(temp==plindromenumber)
		{
			System.out.println("yes palindrom");
		}
		else
		{
			System.out.println("not a palindrome");
		}

	}

}
