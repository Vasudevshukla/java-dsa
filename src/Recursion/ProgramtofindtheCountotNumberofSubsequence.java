package Recursion;

public class ProgramtofindtheCountotNumberofSubsequence {

	
	static int count=0;
	
	public static void subseq(String str)
	{
		if(str.length()==0)
		{
			count++;
			return;
		}
		
		
		String chotaString=str.substring(1);
		subseq(chotaString);
		subseq(chotaString);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
subseq("abc");
System.out.println(count);

	}

}
