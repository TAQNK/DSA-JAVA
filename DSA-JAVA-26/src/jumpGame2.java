
public class jumpGame2 {
	  public int jump(int[] nums) {
	        int jumps = 0 ;
	        int l = 0 ;
	        int r = 0 ;

	        while(r < nums.length - 1){
	            int farthest = Integer.MIN_VALUE ;

	            for(int i = l ; i <= r ; i++){
	                farthest = Math.max(farthest , nums[i] + i);
	            }
	            jumps++;
	            l = r + 1;
	            r = farthest;
	        }
	        return jumps;
	    }
	  
//	  time complexity -> o(n)
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
