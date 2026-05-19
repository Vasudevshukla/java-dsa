package stack;
import java.util.*;
public class stockspan {
	
	/*
	In the Stock Span problem, stock prices arrive one day at a time and for each day we need
	to find how many consecutive previous days (including today) had prices less than or equal
	to today’s price. To solve this efficiently, two stacks are used: one stack stores stock
	prices and the other stores the span already calculated for those prices. When a new price
	arrives, its span starts as 1 (for the current day). Then, while the top of the price stack
	is less than or equal to the current price, those prices are removed and their stored spans
	are added to the current span. This works because each stored span represents a block of
	consecutive days that are already smaller. After removing all smaller or equal prices, the
	current price and its total span are pushed onto the stacks. This way, unnecessary past
	prices are discarded and each price contributes to the span calculation only once.
	*/
	
	int count=1;
	int skip=0;
	int ans;
	Stack<Integer> stk1;
	Stack<Integer> stk2;
	stockspan()
	{
		stk1= new Stack<>();
		stk2= new Stack<>();
	}
	public int next(int price) {
		
		int span=1;
		while(stk1.size()!=0 && stk1.peek()<price)
		{
			stk1.pop();
			span=span+stk2.pop();
		}
		
		stk1.push(price);
		stk2.push(span);
		return span;
}
}
