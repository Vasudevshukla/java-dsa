package prioprityQueue;

import java.util.PriorityQueue;

public class Heapsort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PriorityQueue<Integer> pq=new PriorityQueue<>();
		int arr[]= {1,4,5,3};
		for(int i=0;i<arr.length;i++)
		{
			pq.add(arr[i]);
		}
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=pq.remove();
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
		
		

		
	}

}
