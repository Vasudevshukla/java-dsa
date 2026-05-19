package lecture;
import java.util.*;
public class jzbcx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int leftstar=1;
int rightstar=1;
int nsp=n+2;
while(row<=n)
{
	int i=1;
	while(i<=leftstar)
	{
		System.out.print("*"+"\t");
		i++;
	}
	int j=1;
	while(j<=nsp)
	{
		System.out.print(" "+"\t");
		j++;
	}
	int k=1;
	if(row==n)
	{
		k=2;
	}
	while(k<=rightstar)
	{
		System.out.print("*"+"\t");
		k++;
	}
	leftstar++;
	rightstar++;
	nsp-=2;
	row++;
	System.out.println();
}
	}

}
