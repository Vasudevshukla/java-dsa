
public class linkedlist1 {

	
	
	node head= null;
	public void insertatbegining(int val)
	{
		node newnode=new node(val);
		newnode.next=head;
		head=newnode;
	}
	public void display()
	{
		node temp=head;
		while(temp!=null)
		{
			System.out.println(temp.data);
			temp=temp.next;
		}
	}
	public void insertatend(int val)
	{
		
		if(head==null)
		{
			
		}
		node newnode=new node(val);
		node temp=head;
		while(temp.next!=null)
		{
			temp=temp.next;
		}
		temp.next=newnode;
	}
	
	public int sizeof()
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
	
	public void deletatbeginig()
	{
		if(head==null)
		{
			System.out.println("greeb ko kon luttega");
		}
		node temp=head.next;//phele naya rishta banao 
		head.next=null;//fir purana rishta todo
		head=temp; 
	}
	public void deletAtend()
	{
		if(head==null)
		{
			return;
		}
		node temp=head;
		while(temp.next.next!=null)
		{
			temp=temp.next;
		}
		temp.next=null;
	}
}
