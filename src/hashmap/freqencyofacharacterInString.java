package hashmap;

import java.util.HashMap;

public class freqencyofacharacterInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="vasudev";
		HashMap<Character,Integer> hm= new HashMap();
		char ch[]=str.toCharArray();
		for(int i=0;i<ch.length;i++)
		{
			hm.put(ch[i],hm.getOrDefault(ch[i],0)+1);
		}
		for(Character key:hm.keySet())
		{
			System.out.println( key+" "+hm.get(key));
		}
		

	}

}
