package lecture;
import java.util.*;
public class pppp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int row=1;
		int nsp=0;
		int nst=5;
		while(row<=n)
		{
			int i=1;
			while(i<=nsp)
			{
				System.out.print(" "+"\t");
				i++;
			}
			int j=1;
			while(j<=nst)
			{
				System.out.print("*"+"\t");
				j++;
			}
			if(row<n/2+1)
			{
				nsp+=2;
				nst--;
			}
			else
			{
				nsp-=2;
				nst++;
			}
			row++;
			System.out.println();
			
		}
			
			}

		

		
		
	}


