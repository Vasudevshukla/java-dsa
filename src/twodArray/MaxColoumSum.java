package twodArray;
import java.util.*;
public class MaxColoumSum {
    public static void main (String args[]) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int arr[][]=new int[n][n];
        for(int i=0;i<n;i++)
		        {
		            for(int j=0;j<n;j++)
		            {
		                arr[i][j]=s.nextInt();
		            }
		        }
        int maxSum=0;
        int checksum=0;
        int checkIndex=0;
        for(int j=0;j<n;j++)
        {
            for(int i=0;i<n;i++)
            {
                checksum=checksum+arr[i][j];
            }
            if(checksum > maxSum)
            {
                maxSum=checksum;
                checkIndex=j+1;
            
            }
            checksum=0;

        }
        System.out.print(checkIndex+" "+maxSum);

    }
}