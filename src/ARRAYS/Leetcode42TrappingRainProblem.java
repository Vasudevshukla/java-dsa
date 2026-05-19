package ARRAYS;

public class Leetcode42TrappingRainProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int height[]= {0,1,0,2,1,0,1,3,2,1,2,1};
int n=height.length;
int leftmax[]=new int[n];
int rightmax[]=new int[n];
leftmax[0]=height[0];
rightmax[n-1]=height[n-1];
for(int i=1;i<n;i++)
{
	if(height[i]>leftmax[i-1])
	{
		leftmax[i]=height[i];
	}
	else
	{
		leftmax[i]=leftmax[i-1];
	}
		
}


for(int i=n-2;i>=0;i--)
{
	if(height[i]>rightmax[i+1])
	{
		rightmax[i]=height[i];
	}
	else
		rightmax[i]=rightmax[i+1];
}
int water=0;
for(int i=0;i<n;i++)
{
	water=water+(Math.min(leftmax[i],rightmax[i])-height[i]);
}
System.out.println(water);
	}
}




