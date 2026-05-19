package twodArray;

import java.util.Scanner;

public class BooleanMatrix {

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
		        int brr[][]=new int[m][n];
		        for(int i=0;i<m;i++)
		        {
		            for(int j=0;j<n;j++)
		            {
		                if(arr[i][j]==1)
		                {
		                    
		                    for(int row=0;row<m;row++)
		                    {
		                        brr[row][j]=1;
		                    }
		                    

		                    for(int col=0;col<n;col++)
		                    {
		                        brr[i][col]=1;
		                    }

		                }
		            }
		        }
		        for(int i=0;i<arr.length;i++)
				{
				for(int j=0;j<arr[0].length;j++)
					{
						
						System.out.print(brr[i][j]+" ");
					}
				System.out.println();
				}
		       
		        
		        		




		    }
		

	}


