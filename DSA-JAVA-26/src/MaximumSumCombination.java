import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
// t.c = O(2 (nlog(n)) + klog(k)
//
//Step 1. Understand the problem using a matrix
//Consider:
//a = [1, 4, 7]
//b = [2, 5, 8]
//k = 3;
//
//
//First, sort both arrays in ascending order.
//Arrays.sort(a);
//Arrays.sort(b);
//
//
//Now visualize all possible sums:
//A \ B	2	5	8
//1	3	6	9
//4	6	9	12
//7	9	12	15
//
//We need the three largest sums:
//15, 12, 12
//
//
//Notice that the largest sum is always at the bottom-right corner because both arrays are sorted.
//
//This gives us our starting point.
//Step 2. Create a custom Max Heap
//In your original code, you used:
//PriorityQueue<Integer> maxSumHeap =
//    new PriorityQueue<>(Comparator.reverseOrder());
//
//
//There is one limitation: you're storing only the sum.
//
//But to explore the next possible pairs, we also need their indices.
//
//For example, if we extract (2,2), we need to know where that pair came from so we can generate:
//- (1,2)
//- (2,1)
//Therefore, create a custom class.
//class Pair {
//    int i;
//    int j;
//    int sum;
//
//    Pair(int i, int j, int sum) {
//        this.i = i;
//        this.j = j;
//        this.sum = sum;
//    }
//}
//
//
//Now create a PriorityQueue:
//PriorityQueue<Pair> maxHeap =
//    new PriorityQueue<>((p1, p2) ->
//        Integer.compare(p2.sum, p1.sum)
//    );
//
//
//Why p2.sum - p1.sum is avoided: Subtraction can overflow for extreme integer values. Integer.compare() is safer.
//Step 3. Insert the largest pair
//Instead of iterating through the diagonal as you did previously:
//for (int i = a.length - 1; i > 0; i--) {
//    // ...
//}
//
//
//Start with the largest possible pair.
//int i = a.length - 1;
//int j = b.length - 1;
//
//maxHeap.offer(new Pair(i, j, a[i] + b[j]));
//
//
//For our example:
//a[2] = 7
//b[2] = 8
//
//sum = 15
//
//
//Our heap contains:
//Max Heap
//15
//(2, 2)
//
//
//Step 4. Create a visited set
//Now we need to prevent processing the same pair multiple times.
//
//Your original implementation:
//Set<int[]> visited = new HashSet<>();
//
//
//This doesn't work as expected because Java arrays use reference-based equality.
//
//Instead, we can encode the two indices into a single long.
//Set<Long> visited = new HashSet<>();
//
//
//Create a unique key:
//long key = ((long) i << 32) | (j & 0xffffffffL);
//
//
//This combines two integer indices into one long value.
//
//For example:
//visited.add(key);
//
//
//We will use this whenever we insert a pair into the heap.
//Step 5. Explore neighboring pairs
//This is the most important part of the optimization.
//
//Suppose we extract:
//(2, 2) -> 7 + 8 = 15
//
//
//What should we explore next?
//
//Only two neighboring pairs:
//(1, 2) -> 4 + 8 = 12
//(2, 1) -> 7 + 5 = 12
//
//
//Why only these two?
//
//Because the arrays are sorted in ascending order. Moving left in either dimension cannot increase the sum.
//
//We don't need to explore:
//(1, 1)
//(0, 0)
//
//
//immediately. They can be reached through subsequent neighboring expansions.
//
//Let's write the neighbor insertion logic.
//// First neighbor: move in array A
//int ni = current.i - 1;
//int nj = current.j;
//
//// Second neighbor: move in array B
//int ni2 = current.i;
//int nj2 = current.j - 1;
//
//
//Before inserting either pair, check:
//1. Are the indices valid?
//2. Has this pair already been visited?
//For example:
//if (ni >= 0 && nj >= 0) {
//    // check visited
//    // insert into heap
//}
//
//
//The same applies to the second neighbor.
//Step 6. Extract the largest sum K times
//Now we have the main algorithm.
//while (k > 0 && !maxHeap.isEmpty()) {
//
//    Pair current = maxHeap.poll();
//
//    result.add(current.sum);
//
//    // Generate neighboring pairs
//    // Check boundaries
//    // Check visited
//    // Insert valid pairs
//
//    k--;
//}
//
//
//Every time you remove the largest pair, you generate its two neighbors.
//
//This ensures that the heap always contains the next possible candidates.
//Step 7. Putting the implementation together
//Now let's combine the steps.
//
//class Solution {
//
//    class Pair {
//        int i, j, sum;
//
//        Pair(int i, int j, int sum) {
//            this.i = i;
//            this.j = j;
//            this.sum = sum;
//        }
//    }
//
//    public ArrayList<Integer> topKSumPairs(
//        int[] a, int[] b, int k
//    ) {
//
//        Arrays.sort(a);
//        Arrays.sort(b);
//
//        ArrayList<Integer> result = new ArrayList<>();
//
//        if (a.length == 0 || b.length == 0 || k <= 0) {
//            return result;
//        }
//
//        // Max Heap
//        PriorityQueue<Pair> maxHeap =
//            new PriorityQueue<>(
//                (p1, p2) -> Integer.compare(p2.sum, p1.sum)
//            );
//
//        // Visited indices
//        Set<Long> visited = new HashSet<>();
//
//        // Starting from the largest pair
//        int i = a.length - 1;
//        int j = b.length - 1;
//
//        maxHeap.offer(new Pair(i, j, a[i] + b[j]));
//
//        long key = ((long) i << 32) | (j & 0xffffffffL);
//        visited.add(key);
//
//        // Extract K largest sums
//        while (k > 0 && !maxHeap.isEmpty()) {
//
//            Pair current = maxHeap.poll();
//
//            result.add(current.sum);
//
//            // Neighbor 1: (i-1, j)
//            int ni = current.i - 1;
//            int nj = current.j;
//
//            if (ni >= 0 && nj >= 0) {
//
//                long newKey =
//                    ((long) ni << 32) | (nj & 0xffffffffL);
//
//                if (!visited.contains(newKey)) {
//
//                    visited.add(newKey);
//
//                    maxHeap.offer(
//                        new Pair(ni, nj, a[ni] + b[nj])
//                    );
//                }
//            }
//
//            // Neighbor 2: (i, j-1)
//            ni = current.i;
//            nj = current.j - 1;
//
//            if (ni >= 0 && nj >= 0) {
//
//                long newKey =
//                    ((long) ni << 32) | (nj & 0xffffffffL);
//
//                if (!visited.contains(newKey)) {
//
//                    visited.add(newKey);
//
//                    maxHeap.offer(
//                        new Pair(ni, nj, a[ni] + b[nj])
//                    );
//                }
//            }
//
//            k--;
//        }
//
//        return result;
//    }
//}
//
//
//
//Step 8. Dry run the optimized algorithm
//Let's follow the heap operations for our example.
//a = [1, 4, 7]
//b = [2, 5, 8]
//k = 3
//
//
//Heap simulation
//Extraction 1/3
//
//15
//Extracted pair: (2,2)
//
//Remaining heap (largest first)
//12
//
//12
//
//
//Visited pairs
//
//(2,2), (1,2), (2,1)
//Previous
//Next extraction
//
//Final result:
//[15, 12, 12]
//
//
//Step 9. Understand the time and space complexity
//Let:
//- n = length of array A
//- m = length of array B
//- k = number of largest sums required
//Operation	Complexity
//Sort A	O(n log n)
//Sort B	O(m log m)
//Heap extraction	O(k log k)
//Neighbor insertion	O(k log k)
//Visited set	O(k)
//
//Overall:
//\[
//O(n\log n + m\log m + k\log k)
//\]
//
//Auxiliary space:
//\[
//O(k)
//\]
//
//This is significantly better than generating all n × m pairs and sorting them.
//
//Step 10. Important interview questions
//Make sure you understand these concepts because interviewers can ask follow-up questions.
//
//1. Why do we use a Max Heap?
//
//To always extract the largest available sum without sorting all possible pairs.
//
//2. Why do we use a visited set?
//
//To prevent inserting and processing the same index combination multiple times.
//
//3. Why do we start at the bottom-right corner?
//
//Because both arrays are sorted in ascending order, making this the maximum possible sum.
//
//4. Why explore only two neighbors?
//
//Because moving left in either dimension produces a sum that is less than or equal to the current sum. Those two directions are sufficient to reach every valid pair.
//
//5. Why store indices instead of values?
//
//Different index combinations can produce identical values and sums. We must distinguish the pairs themselves.
//
//6. Why use a custom Pair class?
//
//Because the heap needs to retain the indices along with the sum to generate subsequent candidates.
public class MaximumSumCombination {
	class Pair{
		int i1 ; 
		int i2 ; 
		int sum ;
		
		Pair(int i1 , int i2 , int sum){
			this.i1  = i1 ; 
			this.i2 = i2 ;
			this.sum = sum ;
		}
	}
	public ArrayList<Integer> topKSumPairs(int[] a, int[] b, int k) {
//	     sorting the arrays  
		Arrays.sort(a);
		Arrays.sort(b);
		
		ArrayList<Integer> result = new ArrayList<>();
		PriorityQueue<Pair> maxHeap = new PriorityQueue<>(
			(p1 , p2) ->	Integer.compare(p1.sum, p2.sum));
		
		Set<Long> visited = new HashSet<>();
		
//		starting index
		int i = a.length -1;
		int j = b.length -1;
		
		maxHeap.offer(new Pair(i , j , a[i] + b[j]));
//		unique key to compare
		long key = ((long) i << 32) | (j & 0xffffffffL);
		visited.add(key);
		
		while(k > 0 && maxHeap.size() != 0) {
			
			Pair current = maxHeap.poll();
			result.add(current.sum);
			
//			neighbours
//			(i-1 , j) and ( i , j-1)
			int ni = current.i1 - 1;
			int nj = current.i2 ;
			
			if(ni >= 0 && nj >= 0) {
				
				long newKey =  ((long) ni << 32) | (nj & 0xffffffffL);
				
				if(!visited.contains(newKey)) {
					
					visited.add(newKey);
					maxHeap.offer(new Pair(ni , nj , a[ni] + b[nj]));
				}
			}
			

            // Neighbor 2: (i, j-1)
            ni = current.i1;
            nj = current.i2 - 1;

            if (ni >= 0 && nj >= 0) {

                long newKey =
                    ((long) ni << 32) | (nj & 0xffffffffL);

                if (!visited.contains(newKey)) {

                    visited.add(newKey);

                    maxHeap.offer(
                        new Pair(ni, nj, a[ni] + b[nj])
                    );
                }
            }
            
            k--;

		}
		
		return result;
	}

	public static void main(String[] args) {
		
	}

}
