package stack;

import java.util.*;
public class AddAtbottom {

	
	
	public static void addAtbottomUsingRecursion(Stack<Integer> stk1,int i)
	{
		if(stk1.size()==0)
		{
			stk1.push(i);
			return;
		}
		int top=stk1.pop();
		addAtbottomUsingRecursion(stk1,i);
		
		stk1.push(top);
		
	}
	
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
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Stack<Integer> stk=new Stack<>();
		stk.push(5);
		stk.push(4);
		stk.push(3);
		stk.push(2);
		stk.push(1);
		System.out.println(stk);
		//addAtbottom(stk,0);
		addAtbottomUsingRecursion(stk,0);
		System.out.println(stk);
		for(int x:stk)
		{
			System.out.println(x);
		}

		
	}

}
