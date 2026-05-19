package lecture;

import java.util.Scanner;

public class zjxbcj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int left=1;
int right=1;
int middlespace=2*(n-1);
int rowvalforleft=1;
int rowvalforright=1;
while(row<=n)
{
	int i=1;
	int colvalforleft=rowvalforleft;
	while(i<=left)
	{
		 
		 System.out.print(colvalforleft+" ");
		 colvalforleft++;
		 i++;
	}
	int j=1;
	while(j<=middlespace)
	{
		System.out.print(" "+" ");
		j++;
		
	}
	
	int k=1;
	int colvalforright=rowvalforright;
	while(k<=right)
	{
		System.out.print(colvalforright+" ");
		colvalforright--;
		k++;
		
	}
	row++;
	left++;
	right++;
	middlespace-=2;
	rowvalforright++;
	System.out.println();
}


	}

}
