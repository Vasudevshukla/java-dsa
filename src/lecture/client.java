package lecture;

public class client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ac harier=new ac(true,24,"cooling");
		harier.SwitchOnOFF();
		harier.IncreaseTemp();
		harier.SwitchOnOFF();
		harier.decreastemp();
		System.out.println(harier.temp);
	}

}
