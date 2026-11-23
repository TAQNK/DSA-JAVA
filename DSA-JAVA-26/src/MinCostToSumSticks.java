
public class MinCostToSumSticks {
	 public int connectSticks(List<Integer> sticks) {
	        // Your Code Goes Here

	        PriorityQueue <Integer> minHeap = new PriorityQueue(sticks);

	        int cost = 0 ;

	        while(minHeap.size() > 1){
	            int sum = 0 ;
	            for(int i = 0 ; i <= 1 ; i++){
	                sum += minHeap.poll();
	            }

	            cost += sum;
	            minHeap.offer(sum);
	        }
	        return cost;
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
