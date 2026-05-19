package stack;

import java.util.Stack;

public class inbuiltStack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Stack<Integer> stk=new Stack<>();
		stk.push(20);
		stk.push(30);
		stk.push(40);
		 System.out.println(stk.search(4));
		 for(int x:stk)
		 {
			 System.out.println(x+" ");
		 }
	}

}

