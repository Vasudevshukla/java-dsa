package hashmap;

import java.util.*;
public class inbuilthasmap {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<String,Integer> hm= new HashMap();
		hm.put("vasu",10);
		hm.put("b", 6);
		
		System.out.println(hm);
		System.out.println(hm.get("vasu"));
		System.out.println(hm.getOrDefault("rohan",4));
		System.out.println(hm.containsKey("vasu"));
		//.remove is to remove 
		for(int x:hm.values())
		{
			System.out.print(x+" ");
		}
		System.out.println();
		for(String s:hm.keySet())
		{
			System.out.print(s);
		}
		System.out.println();
		for(Map.Entry<String,Integer> entry:hm.entrySet())
		{
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
		

	}

}
