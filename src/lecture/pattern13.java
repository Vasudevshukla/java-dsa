package lecture;
import java.util.*;
public class pattern13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int nst=1;
int nsp=n-1;
while(row<=n)
{
	int i=1;
	while(i<=nsp)
	{
			System.out.print(" ");	
		i++;
	}
	int j=1;
	while(j<=nst)
	{
		if(j%2==0)
		{
		System.out.print("!");
		}
		else
		{
			System.out.print("*");
		}
		j++;
	}
	row++;
	nsp--;
	nst+=2;
	System.out.println();
}
	}



	}


