package mathsrealtedproblems;

import java.util.Scanner;

public class kthroot {

	public static long power(long x,long k,long n)
    {
		long ans=1;
        if(k==0)
        {
            return 1;
        }
        else
        {
        for(int i=1;i<=k;i++)
        {
            ans=ans*x;
            if(ans>n)
            {
            	return n+1;
            }
         }
        }
        
        return ans;
    }
	 public static long kthroot1(long n,long k)
	    {
		 long low =1;

			long hi= n;

		     long ans=0;

			while(low<=hi) {

				long mid=(low+hi)/2;

				if(power(mid, k,n)<=n) {

					ans=mid;

					low=mid+1;

				}

				else {

					hi=mid-1;

				}
			}
				return ans;

				}

	    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
        int t=s.nextInt();
        while(t>0)
        {
            long n=s.nextLong();
            long k=s.nextLong();
            System.out.println(kthroot1(n,k));
            t--;
        }

	}

}
