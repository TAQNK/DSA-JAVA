import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class topKfrequentELements {
	   public int[] topKFrequent(int[] nums, int k) {
	        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(
	        		(a,b) -> Integer.compare(a.getValue(), b.getValue()));
	        // seprate frequcy handler for heap
	        Map<Integer, Integer> frequency = new HashMap<>();

	        for (int num : nums) {
	            frequency.put(
	                    num,s
	                    frequency.getOrDefault(num, 0) + 1);
	        }
	        // now move in frequency and add elements based on the freq
	        for(Map.Entry<Integer, Integer> item : frequency.entrySet()) {
	        		minHeap.offer(item);
	        		
	        		if(minHeap.size() > k) {
	        			minHeap.poll();
	        		} 
	        }
	        
	        int result[] = new int[k];
	        int i = 0;
	        while(minHeap.isEmpty() != true) {
	        		result[i++] = minHeap.poll().getKey();
	        }
	        return result;

	    }
}
