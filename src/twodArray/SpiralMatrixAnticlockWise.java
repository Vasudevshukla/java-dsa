package twodArray;

import java.util.Scanner;

public class SpiralMatrixAnticlockWise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=s.nextInt();
        int arr[][]=new int[n][m];
             for(int i=0;i<n;i++)
		        {
		            for(int j=0;j<m;j++)
		            {
		                arr[i][j]=s.nextInt();
		            }
		         }
        int MinRow=0;
        int MinCol=0;
        int MaxRow=arr.length-1;
        int MaxCol=arr[0].length-1;
        int totalNumber=m*n;
        int count=0;
        while(count<totalNumber)
        {
        	for(int i=MinRow;i<=MaxRow;i++)
        	{
        		System.out.print(arr[i][MinCol]+","+" ");
                count++;
        	}
        	MinCol++;
        	
        	for(int j=MinCol;j<=MaxCol;j++)
        	{
        		System.out.print(arr[MaxRow][j]+","+" ");
                count++;
        	}
        	MaxRow--;
        	for(int i=MaxRow;i>=MinRow;i--)
        	{
        		System.out.print(arr[i][MaxCol]+","+" ");
                count++;
        	}
        	MaxCol--;
        	for(int j=MaxCol;j>=MinCol;j--)
        	{
        		System.out.print(arr[MinRow][j]+","+" ");
                count++;
        	}
        	MinRow++;
        }
        System.out.print("END");


    
	}

}
