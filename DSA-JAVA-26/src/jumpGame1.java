
public class jumpGame1 {
	 public boolean canJump(int[] nums) {
	        //[3,2,1,0,4]
	        int maxIndex = 0 ;
	        if(nums.length == 1 && nums[0] == 0)return true;
	        for(int index = 0 ; index < nums.length ; index++){
	            if(maxIndex >= index){
	                if(maxIndex < index + nums[index])
	                    maxIndex = index + nums[index];
	                if(maxIndex >= nums.length - 1)
	                    return true;
	                
	            }
	        }   
	        return false;
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
