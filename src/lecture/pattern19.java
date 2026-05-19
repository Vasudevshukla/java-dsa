package lecture;
import java.util.*;
public class pattern19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int leftstar=n/2;
int nsp=1;
int rightstar=n/2;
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
	while(k<=rightstar)
	{
		System.out.print("*"+"\t");
		k++;
	}
	if(row<n/2+1)
	{
		leftstar--;
		rightstar--;
		nsp+=2;
	}
	else {
		leftstar++;
		rightstar++;
		nsp-=2;
	}
	row++;
	System.out.println();
}
	}

}
