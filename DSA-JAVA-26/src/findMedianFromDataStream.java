import java.util.Comparator;
import java.util.PriorityQueue;

public class findMedianFromDataStream {
	class MedianFinder {
	    PriorityQueue<Integer> lowerHalf;
	    PriorityQueue<Integer> upperHalf;

	    public MedianFinder() {
	        lowerHalf = new PriorityQueue<>(Comparator.reverseOrder());
	        upperHalf = new PriorityQueue<>();
	    }

	    public void addNum(int num) {
	        // adding new elements to maxHeap
	        lowerHalf.offer(num);
	        upperHalf.offer(lowerHalf.poll());
	        // mataining the size
	        if (lowerHalf.size() < upperHalf.size()) {
	            lowerHalf.offer(upperHalf.poll());
	        }
	    }

	    public double findMedian() {

	        if ((upperHalf.size() +lowerHalf.size()) % 2 == 0) {
	            // even 
	            return (double) (lowerHalf.peek() + upperHalf.peek()) / 2;
	        } else {
	            // odd
	            return lowerHalf.peek();
	        }

	    }
	}
}
