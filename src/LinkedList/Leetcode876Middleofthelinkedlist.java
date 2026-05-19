package LinkedList;

public class Leetcode876Middleofthelinkedlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		//naive aprroch bhi ha
//		class Solution {
//
//		    public int sizeof(ListNode head)
//		    {
//		        int count=0;
//		        ListNode temp=head;
//		        while(temp!=null)
//		        {
//		            count++;
//		            temp=temp.next;
//		        }
//
//		        return count;
//		    }
//		    public ListNode middleNode(ListNode head) {
//		        ListNode temp=head;
//		        int jump=1;
//		        int stop=(sizeof(head)/2)+1;
//		        while(jump!=stop)
//		        {
//		            temp=temp.next;
//		            jump++;
//		        }
//		        return temp;
//		    }
//		}
		
	//	slow and faster pointer approch 
		//		class Solution {
//		    public ListNode middleNode(ListNode head) {
//		        ListNode fast=head;
//		        ListNode slow=head;
//		        while(fast!=null &&fast.next !=null)
//		        {
//		            fast=fast.next.next;
//		            slow=slow.next;
//		        }
//
//		        return slow;
//
//		    }
//		}
	}

}
