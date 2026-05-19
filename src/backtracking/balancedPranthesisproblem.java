package backtracking;

public class balancedPranthesisproblem {

	
	public static boolean isbalanced(String str)
	{
		int count=0;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)=='(')
			{
				count++;
			}
			else
			{
				if(count==0) {
					return false;
				}
				count--;
			}
		}
		return count==0;
	}
	public static void getpar(int openning,int closeing,String str)
	{
		
		if(openning==0 && closeing==0)
		{
			if(isbalanced(str))
				{
				System.out.println(str);
				return;
				}
		}
		if(openning<0 || closeing<0)
		{
			return;
		}
		
		
		
		getpar( openning-1,closeing,str+"(");
		getpar(openning,closeing-1,str+")");
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
getpar(3,3,"");
	}

}
