package lecture;
import java.util.*;
public class ppatern{ 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();

int row=1;
int nst=1;
while(row<=n)
{
	int i=1;
	while(i<=nst)
	{
		System.out.print("*"+"\t");
	i=i+1;
	}

if(row<n/2+1)
{
	nst++;
}
else
{
	nst--;
}
row=row+1;
System.out.println();
	}

}
}


