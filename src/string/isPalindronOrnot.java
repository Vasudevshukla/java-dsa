package string;

public class isPalindronOrnot {
	 
	public static String Reverse(String str)
	{
		String str1="";
		for(int i=str.length()-1;i>=0;i--)
		{
			str1+=str.charAt(i);
		}
		return str1;
	}
	
	
	public static boolean ispal(String str)
	{
		String str1=Reverse(str);
		if(str1.equals(str))
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="nitin";
		System.out.println(ispal(str));
	}
}


