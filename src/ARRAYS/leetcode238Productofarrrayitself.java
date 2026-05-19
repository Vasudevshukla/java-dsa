package ARRAYS;

public class leetcode238Productofarrrayitself {


	    public static int[] productExceptSelf(int[] nums) {
	        int n=nums.length;
	        int answer[]= new int[n];
	        int leftproduct[]=new int[n];
	        leftproduct[0]=1;
	        for(int i=1;i<n;i++)
	        {
	            leftproduct[i]=nums[i-1]*leftproduct[i-1];
	        }
	        int rightproduct[]=new int[n];
	        rightproduct[n-1]=1;
	        for(int i=n-2;i>=0;i--)
	        {
	            rightproduct[i]=nums[i+1]*rightproduct[i+1];
	        }
	        for(int i=0;i<n;i++)
	        {
	            answer[i]=leftproduct[i]*rightproduct[i];
	        }
	        return answer;

	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {1,2,4,4,5};
		int answer[]=productExceptSelf (arr);
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(answer[i]);
		}
	}

}
