package lecture;
import java.util.*;
public class mxcmsc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int nsp=n/2+1;
int left=1;
int middle=0;
int right=0;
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
		System.out.print("*"+'\t');
		j++;
	}
	int k=1;
	while(k<=middle)
	{
		System.out.print(" "+"\t");
		k++;
	}
	int l=1;
	while(l<=right)
	{
		System.out.print("*"+"\t");
		l++;
	}
	if(row<=n/2+1)
	{
		nsp--;
		middle++;	
	}
	else
	{
		nsp++;
		middle--;
	}
	row++;
	System.out.println();
}
	}

}
