package ARRAYS;

public class ReversingOFArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,2,3,4,5,6};
int j=arr.length-1;
for(int i=0;i<j;i++)
{
	int temp=arr[i];
	arr[i]=arr[j];
	arr[j]=temp;
	j--;
}
 

for(int i=0;i<arr.length;i++)
{
	System.out.print(arr[i]);
}
	}
}
