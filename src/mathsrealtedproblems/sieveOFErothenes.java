package mathsrealtedproblems;

public class sieveOFErothenes {

	    public static void sieve(int n) {
	        // Step 1: Create a boolean array and mark all as true initially
	        boolean[] isPrime = new boolean[n + 1];

	        for (int i = 2; i <= n; i++) {
	            isPrime[i] = true; // assume all numbers are prime initially
	        }

	        // Step 2: Mark multiples of each prime as false
	        for (int i = 2; i * i <= n; i++) {
	            if (isPrime[i]) {
	                // Mark all multiples of i as not prime
	                for (int j = i * i; j <= n; j += i) {
	                    isPrime[j] = false;
	                }
	            }
	        }

	        // Step 3: Print all primes
	        System.out.println("Prime numbers up to " + n + " are:");
	        for (int i = 2; i <= n; i++) {
	            if (isPrime[i]) {
	                System.out.print(i + " ");
	            }
	        }
	    }

	    public static void main(String[] args) {
	        int n = 50; // Change this value to any number you want
	        sieve(n);
	    }
	}
