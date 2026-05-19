package mathsrealtedproblems;

import java.util.Scanner;

public class chebacinumber {
	public static long reverse(long reverse)
	{
		long ans=0;
		while(reverse!=0)
		{
			long lastdigit=reverse%10;
			ans=lastdigit+ans*10;
			reverse=reverse/10;
		}
		return ans;
	}

	public static long min(long lastdigit,long data)
	{
		
		if(lastdigit==9)
        {
            return 9;
        }
		else if(lastdigit>data)
		{
			return data;
		}
		else
		{
			return lastdigit;
		}
	}
		
		public static void main(String[] args) {
			// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
        long n=s.nextLong();
        long reverse=reverse(n);
			long ans=0;
		while(n!=0)
		{
			long lastdigit=n%10;
			long data=9-lastdigit;
			long minlastdigit=min(lastdigit,data);
			ans=minlastdigit+ans*10;
			n=n/10;
		}
		System.out.println(ans);
	}

}
