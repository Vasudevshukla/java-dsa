package string;

public class secondAprochToFindPalindRomeAndReverse {

	public static boolean ispal(String str)
	{
		
		int i=0;
		int j=str.length()-1;
		while(i<j)
		{
			if(str.charAt(i)==str.charAt(j))
					{
				i++;
				j--;
				}
			else
			{
				return false;
			}
			
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="nitin";
		System.out.println(ispal(str));
	}

}
