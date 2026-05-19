
public class pivotsum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,3,7,6,5,6};

for(int i=0;i<arr.length;i++)
{
	int leftsum=0;
	int rightsum=0;
	for(int j=0;j<i;j++)
	{
		leftsum+=arr[j];
	}
	for(int k=i+1;k<arr.length;k++)
	{
		rightsum+=arr[k];
	}
	
	if(leftsum==rightsum)
	{
		System.out.println(i);
	}
	
}

	}

}
