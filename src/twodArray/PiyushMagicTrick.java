package twodArray;

import java.util.Scanner;

public class PiyushMagicTrick {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int m=s.nextInt();
		int k=s.nextInt();
		int S=s.nextInt();
		char arr[][]=new char[n][m];
		 for(int i=0;i<n;i++)
	        {
	            for(int j=0;j<m;j++)
	            {
	                arr[i][j]=s.next().charAt(0);
	            }
	         }	
		 
		 for(int i=0;i<n;i++)
	        {
	            for(int j=0;j<m;j++)
	            {
	          
			
	                if(arr[i][j]=='#')
	                {
	                	break;
	                }
	                else if(arr[i][j]=='*')
	                {
	                	S=S+5;
	                }
	                else
	                {
	                	S=S-2;
	                }
	               if(j != m-1)
	                    {S--;
	                    }
	                    
	               if(k>S)
	               {
	            	   System.out.println("no");
	            	   break;
	               }
	               
	         }
	        } 
		 if(k<S)
		 {
	       System.out.println("yes");
	       System.out.println(S);
		 }      
		   }
		 
	    }	 
	
		

	


