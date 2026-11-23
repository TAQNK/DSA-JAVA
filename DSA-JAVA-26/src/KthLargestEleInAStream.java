
public class KthLargestEleInAStream {
	 public int connectSticks(List<Integer> sticks) {
	        // Your Code Goes Here

	        PrirityQueue <Integer> minHeap = new PrirityQueue(sticks);

	        int cost = 0 ;

	        while(!minHeap.isEmpty()){
	            int sum = 0 ;
	            for(int i = 0 ; i <= 1 ; i++){
	                sum += minHeap.poll();
	            }

	            cost += sum;
	            minHeap.offer(sum);
	        }
	        return cost;
	    }
}
