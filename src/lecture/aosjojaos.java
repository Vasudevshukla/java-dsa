package lecture;
import java.util.*;

public class aosjojaos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int nsp=n/2+1;
int nst=1;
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
		nsp--;
		nst+=2;		
	}
	else {
		nsp++;
		nst-=2;
	}
	row++;
	System.out.println();
}

	}

}
