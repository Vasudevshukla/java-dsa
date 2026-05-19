package stack;

import java.util.ArrayList;

public class customizedstack {
	
	ArrayList<Integer> arr =new ArrayList<>();
	

	
	public void push(int value)
	{
		
		arr.add(value);
	}
	public int pop()
	{
		if(empty())
		{
			System.out.println("Stack is  empty");
			return -1;
		}
		int index=arr.size()-1;
		int topelement=arr.get(index);
		arr.remove(index);
		return topelement;
	}
	public int peek()
	{
		if(empty())
		{
			System.out.println("stack is empty");
			return -1;
		}
		return arr.get(arr.size()-1);
				
	}
	
	public boolean empty()
	{
		if(arr.size()==0)
		{
			return true;
		}
		
		return false;
	}
	
	public boolean  search(int value)
	{
		
		for(int x:arr)
		{
			if(x==value)
			{
				return true;
			}
		}
		return false;
	}
	
	
	
	
	
	
	
	}


