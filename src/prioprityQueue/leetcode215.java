package prioprityQueue;

import java.util.PriorityQueue;


public class leetcode215 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		PriorityQueue<Integer> pq=new PriorityQueue<>();
		int arr[]= {3,2,1,5,6,4};
		int k=2;
		for(int i=0;i<arr.length;i++)
		{
			int j=1;
			while(j<k)
			{
				pq.add(arr[i]);
				j++;
			}
			pq.remove();	
		}
	
		int ans=pq.remove();
		System.out.println(ans);

	}

}
