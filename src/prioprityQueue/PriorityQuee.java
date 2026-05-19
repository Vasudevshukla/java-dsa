package prioprityQueue;

import java.util.PriorityQueue;

public class PriorityQuee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
PriorityQueue<Integer> pq= new PriorityQueue();
pq.add(10);
pq.add(20);
pq.add(3);
pq.add(1);
System.out.println(pq.peek());
System.out.println(pq);
pq.remove();
System.out.println(pq);


}

}
