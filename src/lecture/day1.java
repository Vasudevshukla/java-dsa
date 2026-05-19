package lecture;

public class day1 {


	private int bankbalance;
	int password;
	public int getBankbalance(int password) {
		if(this.password==password)
		{
			System.out.println(this.bankbalance);
			return bankbalance;
			
		}
		else
		{
			System.out.println("nikal lawde");
			return -1;
		}
		
	}
	public void setBankbalance(int password,int newbankbalance) {
		if(this.password==password)
		{
		this.bankbalance = newbankbalance;
		}
		else
		{
			System.out.println("nikal lawde ");
		}
		
	}
	
	
	day1(int bankbalance,int password )
	{
		this.bankbalance=bankbalance;
		this.password=password;
	}
	
}
