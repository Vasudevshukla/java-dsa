package hashmap;

import java.util.HashMap;

public class CheckFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,1,10,3,10,1,1,3,10};
		HashMap<Integer,Integer> hm=new HashMap();
		for(int i=0;i<arr.length;i++)
		{
			 if(hm.containsKey(arr[i]))
			 {
				 int oldfreq=hm.get(arr[i]);
				 hm.put(arr[i],oldfreq+1);
			 }
			 else
			 {
				 hm.put(arr[i], 1);
			 }
		}
		for(int x:hm.keySet())
		{
			System.out.println(x+" "+hm.get(x));
		}
		
	}

}
