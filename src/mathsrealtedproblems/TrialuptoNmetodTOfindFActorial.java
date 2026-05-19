package mathsrealtedproblems;

import java.util.ArrayList;
import java.util.Scanner;

public class TrialuptoNmetodTOfindFActorial {

	Scanner s=new Scanner(System.in);
	public static ArrayList<Integer> facttorootN(ArrayList<Integer> arr,int n)
	{
		int cout=0;
		double root=(int)Math.sqrt(n);
		for(int i=1;i<=root;i++)
		{
			if(n%i==0)
			{
				cout++;//number of factor pairs we got
				arr.add(i);
				if(i==n/i)
				{
					continue;//perfect square condition
				}
				arr.add(n/i);
			}
		}
		if(cout==1)
		{
			System.out.println("it is a prime number");
		}
		return arr;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
int n=s.nextInt();
ArrayList<Integer> arr=new ArrayList<>();
System.out.println(facttorootN(arr,n));
	}

}
