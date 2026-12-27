// This program sorts an array containing 0, 1, and 2 in ascending order using the Dutch National Flag Algorithm
package Time_and_Space_Complexity;

public class Dutch_National_Flag_Problem {

	public static void main(String[] args) {
		
		int[] arr = {1, 1, 0, 2, 1, 0, 2 };
		int[] ans = sort(arr);
		display(ans);

	}
	
	public static int[] sort(int[] arr) {
		int low = 0, mid = 0, high = arr.length-1;
		
		while (mid <= high) {
			 if (arr[mid] == 0) {
				 // Swap element at low and mid index and then increment low and mid
				 swap(arr, low, mid);
				 mid++;
				 low++;
				 
			 } else if (arr[mid] == 1) {
				 // increment mid only
				 mid++;
				 
			 } else {
				 // Swap element at mid and high index and then decrement the high only
				 swap(arr, mid, high);
				 high--;
				 
			 }
		}
		
		return arr; 
				
	}
	
	public static void swap(int[] arr, int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
	
	public static void display(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}

}
