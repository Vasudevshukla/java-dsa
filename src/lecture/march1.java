package lecture;

public class march1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 7;
		int row = 1;
		int left = 3;
		int nsp =1;
		int right=3;		
		while (row <= n) {
			int i = 1;
			while (i <= left) {
				System.out.print("*");
                  i = i + 1;
			}
			int j = 1;
			while (j <= nsp)
				System.out.print(" " + " ");
				j = j + 1;
			}
int k=1;
while(k<=right)
{
	System.out.print("*");
	k=k+1;
}
	
			if (row < 4) {
				left=left-1;
				nsp = nsp+2;
				right = right-1;
			} else {
				left=left+1;
				nsp = nsp-2;
				right=right+1;
			}
			row = row + 1;
			System.out.println();

		}

	}


