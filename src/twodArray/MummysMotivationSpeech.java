package twodArray;

import java.util.Scanner;

public class MummysMotivationSpeech {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int arr[][]=new int[n][n];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                arr[i][j]=s.nextInt();
            }
        }
        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(arr[i][j]!=0)
                {
                    System.out.println("false");
                    return ;
                }
            }
        }
        System.out.println("true");


	}

}
