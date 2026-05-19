package ndApproch;

import java.util.Scanner;

public class day4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int arr[]= { 7, 3, 2, 4, 9, 12, 56};
//		Arrays.sort(arr);
//		int m=3;
//	   // int minAns[]=new int[arr.length-m+1]; 
//		int min=Integer.MAX_VALUE;
//		int check=0;
//		int i=0;
//		int j=m-1;
//		while(j<arr.length)
//		{
//			check=arr[j]-arr[i];
//			if(check<min)
//			{
//				min=check;
//			}
//			i++;
//			j++;
//			
//		}
//		//Arrays.sort(minAns);
//		System.out.println("the minmum diffrence is");
//		System.out.println(min);
		Scanner s=new Scanner(System.in);
		int arr[][]= new int[3][3];
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				arr[i][j]=s.nextInt();
			}
		}
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}
