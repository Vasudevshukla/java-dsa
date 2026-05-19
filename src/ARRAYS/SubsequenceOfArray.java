package ARRAYS;

public class SubsequenceOfArray {
	
	public static void sebseq(int arr[],int i,String ans)
	{
		if(i==arr.length)
		{
			System.out.println(ans);
			return;
		}
		int j=arr[i];
		sebseq(arr,i+1,ans+j);
		sebseq(arr,i+1,ans);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,2,3};
int i=0;
sebseq(arr,i,"");


	}

}
