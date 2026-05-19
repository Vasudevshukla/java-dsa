package ArrayList;

import java.util.ArrayList;

public class subsequenceOnArraylist {

	
	
	public static void subseq(int arr[],int i,ArrayList<Integer> ans)
	{
		if(i==arr.length)
		{
			System.out.println(ans);
			return;
		}
		
		ans.add(arr[i]);
		subseq(arr,i+1,ans);
		ans.remove(ans.size()-1);
		subseq(arr,i+1,ans);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList<Integer> ans= new ArrayList<>();
int arr[]= {1,2,3};
int i=0;
subseq(arr,i,ans);
	}

}
