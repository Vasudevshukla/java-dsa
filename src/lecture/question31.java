package lecture;
import java.util.*;
public class question31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int row=1;
int nst=5;
while(row<=n)
{
	int i=1;
	int count=n;
	while(i<=nst)
	{
		if(count==row)
		{
			System.out.println("*"+"\t");
			count--;
		}
			System.out.print(count+"\t");
		
		i++;
	}
	row++;
	System.out.println();
}
	}

}
