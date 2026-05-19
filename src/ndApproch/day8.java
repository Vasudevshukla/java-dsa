package ndApproch;

import java.util.Arrays;

public class day8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,2,1};
		int ans=0;
		int temp[]=new int [arr.length];
		Arrays.sort(arr);
		
		for(int i=0;i<temp.length;i++)
		{
			int min=arr[i];
			if(min>temp[i])
			{
				for(int j=0;j<temp.length;j++)
				{
					temp[j]=temp[j]+1;
				}
				
				ans++;
			}
			
			
		}
		
		for(int i:temp)
		{
			System.out.print(i);
		}
		System.out.println(ans);

	}

}
