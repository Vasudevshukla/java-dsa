package lecture;

import java.util.Arrays;

class findtheminimumnumerinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {2,3,4,2,4,};
		int smallest=arr[0];
		int index=0;
		for(int i=1;i<arr.length;i++)
		{
		   if(arr[i]<smallest)
		   {
			   smallest=arr[i];
			   index=i;
		   }
		}
		System.out.println(index);
	}

}
