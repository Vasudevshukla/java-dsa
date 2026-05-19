package oops;

public class cleint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ac.a++;
		System.out.println(ac.a);
		
		ac harier=new ac(true,24,"colling");
		harier.a++;
		System.out.println(ac.a);
		ac voltas=new ac(false,0,"dry");
		System.out.println(harier.isOn);
		harier.isOn=true;
		System.out.println(voltas.mood);
		harier.temp=3;
		System.out.println(harier.temp);
		harier.swithonof();
		harier.mood="fan";
		System.out.println(harier.mood);
		System.out.println(harier.temp);
	}

}
