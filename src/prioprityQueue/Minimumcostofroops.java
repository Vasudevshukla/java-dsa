package prioprityQueue;

import java.util.PriorityQueue;

public class Minimumcostofroops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int arr[]= {4,2,3,6};
			int cost=0;
			PriorityQueue<Integer> pq=new PriorityQueue<>();
			for(int i=0;i<arr.length;i++)
			{
				pq.add(arr[i]);
			}
			
//			for(int i=0;i<arr.length-1;i++) 
//			  
//			{
//				int val1=pq.remove();
//				int val2=pq.remove();
//				pq.add(val1+val2);
//				 cost= cost+(val1+val2);
//			
//			}
			
			while(pq.size()>1)
			{
				int val1=pq.remove();
				int val2=pq.remove();
				pq.add(val1+val2);
				cost=cost+val1+val2;
			}
			System.out.println(cost);
	}

}
