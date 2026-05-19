package stack;

import java.util.Stack;

public class reverseAStack {
	
	
	public static void addAtbottom(Stack<Integer> stk,int i )
	{
		
		Stack<Integer> stk2=new Stack<>();
		while(stk.size()!=0)
		{
			stk2.push(stk.pop());
		}
		stk.push(i);
		while(stk2.size()!=0)
		{
			stk.push(stk2.pop());
		}
		
	}
	
	public static  void  usingrecursion(Stack<Integer> stk)
	{
		if(stk.size()==0)
		{
			return ;
		}
		int top= stk.pop();
		 usingrecursion(stk);
		 addAtbottom(stk,top);
	}
	
	
	public static Stack<Integer> reverse(Stack<Integer> stk)
	{
		Stack<Integer> stk2=new Stack<>();
		while(stk.size()!=0)
		{
			stk2.push(stk.pop());
		}
		
		
		return stk2;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> stk=new Stack<>();
		stk.push(1);
		stk.push(2);
		stk.push(3);
		stk.push(4);
		stk.push(5);
		System.out.println(stk);
		
//		Stack<Integer> stk2=reverse(stk);
//		System.out.println(stk2);
		 usingrecursion(stk);
		System.out.println(stk);
		
	}

}
