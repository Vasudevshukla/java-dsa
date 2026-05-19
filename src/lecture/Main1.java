package lecture;
import java.util.*;
public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int left=n/2;
int right=n/2;
int nsp=1;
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
	else
	{
		int j=1;
		while(j<=left)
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
		while(l<=right)
		{
			System.out.print("*"+"\t");
			l++;
		}
		if(row<n/2+1)
		{
			left--;
			right--;
			nsp+=2;
		}
		else
		{
			left++;
			right++;
			nsp-=2;
		}
	}
	row++;
	System.out.println();
		
	}
}
	}

