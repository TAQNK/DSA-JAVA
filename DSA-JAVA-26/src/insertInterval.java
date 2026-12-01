import java.util.ArrayList;

public class insertInterval {
	 public int[][] insert(int[][] intervals, int[] newInterval) {
	        ArrayList<int[]> result = new ArrayList<>();

	       
	        int i = 0 ;
//	        adding inertvals that dont overlap 
	        while(i < intervals.length && intervals[i][1] < newInterval[0]){
	            result.add(intervals[i++]);
	        }
//	        merging the overlapped intervals
	        while(i < intervals.length && intervals[i][0] <= newInterval[1]){
	            newInterval[0] = Math.min(newInterval[0] , intervals[i][0]);
	            newInterval[1] = Math.max(newInterval[1] , intervals[i][1]);
	            i++;
	        }

	        result.add(newInterval);

	        // now add the remaining intervals if any
	        while(i < intervals.length){
	            result.add(intervals[i++]);
	        }

	        return result.toArray(new int[result.size()][] );
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
