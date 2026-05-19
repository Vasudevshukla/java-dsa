package string;

public class ToconvertSmallerToCapitalAlfabets {
	
	public static String convert(String str)
	{
		String str1="";
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch>='a' && ch<='z')
			{
				char ch2=(char)(ch-32);
				 str1+=ch2;
			}
			else
			{
				char ch2=(char)(ch+32);
				 str1+=ch2;
			
			}
		}
		return str1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	String str="ADFssdfsDFsdf";
			System.out.println(convert(str));
	}

}
