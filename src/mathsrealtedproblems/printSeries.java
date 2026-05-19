package mathsrealtedproblems;
import java.util.*;
public class printSeries {

	 public static boolean Mulitpleofn2(int n1,int n2)
	    {
	        if(n1%n2==0)
	        {
	            return true;
	        }
	        else{
	            return false;
	        }
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		   
		Scanner s=new Scanner(System.in);
		        int N1=s.nextInt();
		       int N2=s.nextInt();
		       int i=1;
		       int count=0;
		        while(count<N1)
		        {
		            int data=(3*i)+2;
		            if(Mulitpleofn2(data,N2))
		            {
		                
		            }
		            else
		            {
		                System.out.println(data);
		                count++;
		            }
		            i++;
		        }
		        
		    }
		}
	


