package lecture;

import java.util.Scanner;

public class demooooo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int space = 4;
		int rows=1;
		int nst = 1;
		while(rows<=n) {
			int i=1;
			while(i<=space) {
				System.out.print(" \t");
				i++;
			}
			
			int j=1;
			int k = rows;
			while(j<=nst) {
				System.out.print(k+"\t");
				if(j<rows) {
					k++;
				}else {
					k--;
				}
				j++;
			}
			
			
			nst+=2;
			rows++;
			space--;
			System.out.println();
	}

}
}
