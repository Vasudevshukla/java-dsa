package mathsrealtedproblems;

import java.util.ArrayList;

public class isPrime {
public static ArrayList<Integer> facttorootN(ArrayList<Integer> arr,int n)
{
	int cout=0;
	double root=(int)Math.sqrt(n);
	for(int i=1;i<=root;i++)
	{
		if(n%i==0)
		{
			cout++;
			arr.add(i);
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
int n=13;
ArrayList<Integer> arr=new ArrayList<>();
System.out.println(facttorootN(arr,n));
}
}


	