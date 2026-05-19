package mathsrealtedproblems;

import java.util.Arrays;
import java.util.Scanner;

public class shoppingproblem {
	
	public static int count(int n)
    {
        int count=0;
        while(n!=0)
        {
            n=n/10;
            count++;
        }

        return count;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int count1=count(n);
        int arr[]=new int[count1];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=n%10;
            n=n/10;
        }
        Arrays.sort(arr);
        int i=1;
        while(i<=count1)
        {
            System.out.print(arr[0]);
            i++;
        }
	}

}
