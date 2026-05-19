package Sorting;

import java.util.Arrays;

public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= { 3,4,1,9,56,7,9,12};
Arrays.sort(arr);
for(int i=0;i<arr.length;i++)
{
	System.out.print(arr[i]+" ");
}
int m=5;
int minAns[]=new int[(arr.length-m)+1]; 
int i=0;
int j=m-1;
while(j<=arr.length)
{
	minAns[i]=arr[j]-arr[i];
	
}
Array.sort()


	}

}
