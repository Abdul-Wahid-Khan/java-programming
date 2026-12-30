package Backtracking;

public class CoinChangeCoinRespect {

    public static void main(String[] args) {
    	
    	coinChangeCoinRespect(new int[] {2, 3, 5, 6}, 0, 10, "");
    	
    }

    public static void coinChangeCoinRespect(int[] denom, int vidx, int amount, String ans) {
    	
    	if (amount == 0) {
    		System.out.println(ans);
    		return;
    	}
    	
    	if (amount < 0 || vidx == denom.length) { // amount < 0 -> Amount becomes negative  /  vidx == denom.length -> All coins have been checked.
    		return;
    	}
    	
    	// First recursive call –> Include coin
    	coinChangeCoinRespect(denom, vidx, amount - denom[vidx], ans + denom[vidx]);
    	
    	// Second recursive call –> Exclude coin
    	coinChangeCoinRespect(denom, vidx + 1, amount, ans);
    }
       
}    