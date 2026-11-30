import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class nMeetingInARoom {
	 public ArrayList<Integer> maxMeetings(int[] s, int[] f) {
	        // code here
	        int meetings[][] =new int[f.length][];
	        
	        for(int i =  0  ; i < meetings.length ; i++){
	            meetings[i] = new int[]{s[i] , f[i] , i + 1};
	        }
	        
	        // now sort
	        
	        Arrays.sort(meetings , (a,b) -> Integer.compare(a[1] , b[1]));
	        
	        ArrayList<Integer> result = new ArrayList<>();
	        int freeTime = meetings[0][1];
	        result.add(meetings[0][2]);
	        for(int i = 1; i < meetings.length ; i++){
	            
	            if(freeTime < meetings[i][0]){
	                // that meeting can happen
	                freeTime = meetings[i][1];
	                
	                result.add(meetings[i][2]);
	            }
	        }
	        Collections.sort(result);
	        return result;
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
