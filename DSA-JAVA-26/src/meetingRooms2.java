
public class meetingRooms2 {
	 public int minMeetingRooms(int[] start, int[] end) {
	        // code here
	        Arrays.sort(start);
	        Arrays.sort(end);
	        
	        int maxRooms = 0;
	        int currentRooms = 0;
	        
	        int i = 0 , j = 0;
	        while(i < start.length && j < end.length){
	        
	            if(start[i] < end[j]){
	                currentRooms ++;
	                i++;
	            }else{
	                currentRooms --;
	                j++;
	            }
	            
	            maxRooms = Math.max(maxRooms , currentRooms);
	        }
	        
	        return maxRooms;
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
