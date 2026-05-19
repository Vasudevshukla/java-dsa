package lecture;

public class ac {
	
	
	//static variables
	boolean ison;
	int temp;
	String mood;
	//behavoit
	
	ac(boolean ison,int temp, String mood)
	{
		this.ison=ison;
		this.temp=temp;
		this.mood=mood;
	}
	public void SwitchOnOFF()
	{
		if(ison==false)
		{
			ison=true;
		}
		else
		{
			ison=false;
		}
	}
	
	public void IncreaseTemp()
	{
		if(ison==true)
		{
			if(temp<30)
			{
				temp=temp+1;
			}
			else
			{
				System.out.println("maximmum temp reached");
			}
		}
		else
		{
			System.out.println("your ac is off");
		}
	}
	public void decreastemp()
	{
		if(ison==true)
		{
			if(temp>16)
			{
				temp=temp-1;
			}
			else
			{
				System.out.println("minimum temp reached");
			}
		}
		else
		{
			System.out.println("your ac is off");
		}
	}

}
