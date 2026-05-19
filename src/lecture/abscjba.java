package lecture;
import java.util.*;
public class abscjba {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s= new Scanner(System.in);
int n=s.nextInt();
int row=1;
int nsp=0;
int left=1;
int middlespace=n-2;
int right=1;
while(row<=n)
{
	int i=1;
	while(i<=nsp)
	{
		System.out.print(" "+"\t");
		i++;
	}
	int j=1;
	while(j<=left)
	{
		System.out.print("*"+"\t");
		j++;
	}
	int k=1;
	while(k<=middlespace)
	{
		System.out.print(" "+"\t");
		k++;
	}
	int l=1;
		if(row==n/2+1)
		{
			l=2;
		}
		while(l<=right)
		{	System.out.print("*"+"\t");
		l++;
	}
	if(row<n/2+1)
	{
		nsp++;
		middlespace-=2;
	}
	else
	{
		nsp--;
		middlespace+=2;
	}
	row++;
	System.out.println();
}
	}

}
