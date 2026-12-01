
public class mergeIntervals {
	 public int[][] merge(int[][] intervals) {
	        ArrayList<int[]> result= new ArrayList<>();
	        Arrays.sort(intervals , (a , b) -> Integer.compare(a[0] , b[0]));
	        result.add(intervals[0]);

	        for(int i = 1 ; i < intervals.length ; i++){
	            // if they overlap
	            int[] last = result.get(result.size() -1 );
	            if(last[1] >= intervals[i][0]){
	                last[0] = Math.min(intervals[i][0] , last[0]);
	                last[1] = Math.max(intervals[i][1] , last[1]);
	             
	            }
	            else{
	                result.add(intervals[i]);
	            }
	        }
	        return result.toArray(new int[result.size()][]);

	    }
}
