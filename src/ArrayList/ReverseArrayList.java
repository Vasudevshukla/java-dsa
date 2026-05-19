package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class ReverseArrayList {

	public static ArrayList<Integer> revrse(ArrayList<Integer> arr)
	{
		int i=0;
		int j=arr.size()-1;
		while(i<j)
		{
			int temp=arr.get(i);//when you want to get value at an index then do that
			arr.set(i, arr.get(j));//when we want to replace someting use set
			arr.set(j, temp);
			i++;
			j--;
		}
		
		return arr;
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ArrayList<Integer> arr= new ArrayList<>(Arrays.asList(1,3,3,4,45,5,5));
		for(int i:arr)
		{
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.println(revrse(arr));
	}

}
