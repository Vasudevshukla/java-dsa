package oops;

public class ac {

	static int a=90;
	public boolean isOn;
	protected  int temp;
	String mood;
	
	ac(boolean a ,int b,String c)
	{
		this.isOn=a;
		temp=b;
		mood=c;
	}
	 public  void swithonof()
	{
		
		if(isOn==true)
		{
			System.out.println("i called you");
			isOn=false;
		}
		else
		{
			isOn=true;
		}
	}
	public void increasetemp()
	{
		if(isOn==true)
		{
			if(temp<30)
			{
				temp++;
			}
		}
	}
	public void dectemp()
	{
		if(isOn==true)
		{
			if(temp>16)
			{
				temp--;
			}
		}
	}
}
