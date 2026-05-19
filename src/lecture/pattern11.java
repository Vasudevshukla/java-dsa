package lecture;
import java.util.*;
public class pattern11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int nsp=n-1;
int nst=1;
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
		System.out.print("*"+" ");
		j++;
	}
	row++;
	nst++;
	nsp--;
	System.out.println();
}
	}

}
