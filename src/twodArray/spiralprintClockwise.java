package twodArray;

import java.util.Scanner;

public class spiralprintClockwise {

	public static void main(String[] args) {
		
		 
		        Scanner s=new Scanner(System.in);
		        int m=s.nextInt();
		        int n=s.nextInt();
		        int arr[][]= new int[m][n];
		        for(int i=0;i<m;i++)
		        {
		            for(int j=0;j<n;j++)
		            {
		                arr[i][j]=s.nextInt();
		            }

		        }
		        int minrow=0;
		        int mincol=0;
		        int maxrow=m-1;
		        int maxcol=n-1;
		        int total=m*n;
		        int count=0;
		        while(count<total)
		        {
		            for(int j=mincol;j<=maxcol&& count<total;j++)
		            {
		                System.out.print(arr[minrow][j]+", ");
		                count++;
		            }
		            minrow++;
		            for(int i=minrow;i<=maxrow && count<total;i++)
		            {
		                System.out.print(arr[i][maxcol]+", ");
		                count++;
		            }
		            maxcol--;
		            for(int j=maxcol;j>=mincol && count<total;j--)
		            {
		                System.out.print(arr[maxrow][j]+", ");
		                count++;
		            }
		            maxrow--;

		            for(int i=maxrow;i>=minrow && count<total;i--)
		            {
		                System.out.print(arr[i][mincol]+", ");
		                count++;
		            }
		            mincol++;
		        }
		        System.out.print("END");




	}

}
