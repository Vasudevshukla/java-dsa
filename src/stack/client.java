package stack;

public class client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		customizedstack stk =new customizedstack();
		stk.push(10);
		stk.push(20);
		stk.push(30);
		System.out.println(stk.pop());
		System.out.println(stk.peek());
		System.out.println(stk.pop());
		System.out.println(stk.pop());
		System.out.println(stk.peek());
		System.out.println(stk.pop());
		System.out.println(stk.empty());

	}

}
