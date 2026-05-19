package Recursion;

public class subsequenceProblem {
	
	
	public static void subseque(String str,String ans)
	{
		if(str.length()==0)
		{
			System.out.println(ans);
			
			return;
		}
		
		
		char ch=str.charAt(0);
		//in every call if ch got included or not the string become smaller 
		String chotaString=str.substring(1);
		// ch wants to be included in subsequence
		subseque(chotaString,ans+ch);
		// ch doesnt wants to be included in subsequence
		subseque(chotaString,ans);
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		subseque("abc","");
	System.out.println();
}
	}


