// This program calculates the power of a number in O(log n) time using recursion. This technique is called Fast Exponentiation (Binary Exponentiation)
package Time_and_Space_Complexity;

public class Power_Function_in_Log_n {

	public static void main(String[] args) {
		
		System.out.println(power(3, 6));
		
	}
	
	public static int power(int x, int n) {
		if (n == 0) {
			return 1;
		}
		
		int pnb2 = power(x, n/2);
		if (n % 2 == 1) {
			return pnb2 * pnb2 * x;
		} else {
			return pnb2 * pnb2;
			
		}
	}

}
