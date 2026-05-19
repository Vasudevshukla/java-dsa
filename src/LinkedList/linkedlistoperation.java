package LinkedList;

public class linkedlistoperation {

	
	node head;
	int a;
	public void insertAtbegining(int val)
	{
		// creation of new node
		node newnode=new node(val);
		//linking of the node at begin
		newnode.next=head;
		// change the name of the new node
		head=newnode;
	}
	public void insertAtend(int val)
	{
		if(head==null)
		{
			this.insertAtbegining(val);
//			System.out.println("null pointer error");
	return ;
		}
		// creation of new node
		node newnode=new node(val);
		
		node temp=head;
		while(temp.next != null)
		{
			
			temp=temp.next;
		}
		temp.next=newnode;
	}
	public int getsie()
	{
		int count=0;
		node temp=head;
		while(temp!=null)
		{
			count++;
			temp=temp.next;
		}
		return count;
	}
	
	public void deleteAtbegining()
	{if(head==null )
	{
		return;
	}
		node temp=head.next;//pehle jodo 
		head.next=null;//fir todo 
		head=temp;
	}	
		
	public void deletATend()
		{
		
		if(head==null)
		{
			return;
		}
		else if(head.next==null)
		{
			this.deleteAtbegining();
			System.out.println("only one element was there");
		}
		else {
			
			node temp=head;
			while(temp.next.next!=null)
			{
				temp=temp.next;
			}
			temp.next=null;
		}
			
		}
	
	public void display()
	{
		
		node temp=head;
		while(temp!=null)
		{
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		
	}
	
	public void reverese(node head)
	{
		node temp=head;
		while(temp!=null)
		{
			node temp1=temp;
			temp.next=null;
			temp=temp.next;
			temp.next=temp1;
			head=temp;
		}
	}
}
