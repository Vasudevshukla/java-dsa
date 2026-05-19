package mathsrealtedproblems;
import java.util.*;

public class shoppinnGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s= new Scanner(System.in);
		int t=s.nextInt();//number of test cases
		while(t>0) {
			int m=s.nextInt();//maximum smarthphones ayush can buy 
			int n=s.nextInt();//maximun smartphones harshit can buy
			Shopping(m,n);
		t--;
		}

			}
		 	public static void Shopping(int m,int n){
				int A=0;
				int H=0;
				int turn=1;
				while(true) {
					A=A+turn;
					if(A>m) {
						System.out.println("Harshit");
						return;
					}
					turn++;
					H=H+turn;
					if(H>n) {
						System.out.println("Aayush");
						return;
					}
					turn++;
				}
		
	}
}

