package LinkedList;

public class client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//creation of node 
		node obj1=new node(10);
		node obj2=new node(20);
		node obj3=new node(30);
		//creating a link between nodes  
		
		
		obj1.next=obj2;
		obj2.next=obj3;
		//tail node has no next link
		obj3.next=null;
		node temp=obj1;
		while(temp!=null)
		{
			System.out.print(temp.data);
			temp=temp.next;
		}
		
	}

}
