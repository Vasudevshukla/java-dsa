package twodArray;

import java.util.Scanner;

public class demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s=new Scanner(System.in);
		System.out.println("enter the number of rows");
		int row=s.nextInt();
		System.out.println("enter the number of coloums");
		int colown=s.nextInt();
		//creation of an 2d array
		int arr[][]=new int[row][colown];
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
				arr[i][j]=s.nextInt();
			}
		}
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}
		System.out.println();
		 
		//short and way of creating 2d array
		
		int nums[][]= {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
		for(int i=0;i<nums.length;i++)
		{
			for(int j=0;j<nums[0].length;j++)
			{
				System.out.print(nums[i][j]+"\t");
			}
			System.out.println();
		}
	}

}
