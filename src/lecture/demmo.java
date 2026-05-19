package lecture;

public class demmo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		int rows = 1;
		int space = n-1;
		while(rows<=n) {
			int a = 1;
			while(a<=space) {
				System.out.print("  ");
				a++;
			}
			space--;
			
			int i = 1;
			int j = 1;
			while(i<=2*rows-1) {
				System.out.print(j+" ");
				if(i<rows) {
					j++;
				}else {
					j--;
				}
				i++;
			}
			rows++;
			System.out.println();
	}

	}
}

