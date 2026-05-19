package lecture;
import java.util.*;
public class pattern10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int nsp=0;
int nst=n;
while(row<=n)
{
	int i=1;
	while(row<=nsp)
	{
		System.out.print(" "+"\t");
		i++;
	}
	int j=1;
	while(row<=nst)
	{
		System.out.print("*"+"\t");
		j++;
	}
	row++;
	nsp++;
	nst-=2;
	System.out.println();
}
		
		
		
		
		
	}

}
