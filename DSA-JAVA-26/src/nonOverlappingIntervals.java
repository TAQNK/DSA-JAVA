
public class nonOverlappingIntervals {
	public int eraseOverlapIntervals(int[][] intervals) {
	      // similar to n meeting in a room 
	        Arrays.sort(intervals , (a,b) -> Integer.compare(a[1] , b[1]));
	          int end = intervals[0][1];
	        int nonOverlapped = 1 ;
	        for(int i = 1 ; i < intervals.length ; i++){
	            if(end <= intervals[i][0]){
	                end = intervals[i][1];
	                nonOverlapped ++;
	            }
	        }
	        return intervals.length - nonOverlapped ;// overlapped
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
