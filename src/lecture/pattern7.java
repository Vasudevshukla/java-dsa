package lecture;
import java.util.*;
public class pattern7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int leftstar=1;
int nsp=n-2;
int rightstar=1;
while(row<=n)
{
	if(row==1 || row==n)
		{
		int i=1;
			while(i<=n)
			{
				System.out.print("*"+"\t");
				i++;
			}
		}
	else {
	int j=1;
	while(j<=leftstar)
	{
		System.out.print("*"+"\t");
		j++;
	}
	int k=1;
	while(k<=nsp)
	{
		System.out.print(" "+"\t");
		k++;
	}
	int l=1;
	while(l<=rightstar)
	{
		System.out.print("*"+"\t");
		l++;
	}
	}
    row++;
	System.out.println();

	}
	}
}
