package lecture;
import java.util.*;
public class pajsbdj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s= new Scanner(System.in);
		int n=s.nextInt();
		int row=1;
		int nst=5;
		while(row<=n)
		{
			int i=1;
			while(i<=nst)
			{
				System.out.print("*"+"\t");
				i++;
			}
		row++;
		nst=nst;
		System.out.println();
		}
		
	}

}
