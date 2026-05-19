package mathsrealtedproblems;
import java.util.*;

public class dout {

	
	
	    public static long reverse(long num) {
	        long ans = 0;
	        while (num != 0) {
	            long lastdigit = num % 10;
	            ans = lastdigit + ans * 10;
	            num /= 10;
	        }
	        return ans;
	    }

	    public static void main(String args[]) {
	        Scanner s = new Scanner(System.in);
	        long n = s.nextLong();
	        long rev = reverse(n);
	        long ans = 0;
	        boolean firstDigit = true;

	        while (rev != 0) {
	            long lastdigit = rev % 10;
	            long data = 9 - lastdigit;
	            long chosen;

	            if (firstDigit) {
	                // don’t allow leading zero
	                if (data == 0) {
	                    chosen = lastdigit;
	                } else {
	                    chosen = Math.min(lastdigit, data);
	                }
	                firstDigit = false;
	            } else {
	                chosen = Math.min(lastdigit, data);
	            }

	            ans = chosen + ans * 10;
	            rev /= 10;
	        }
	        System.out.println(ans);
	    }
	}
