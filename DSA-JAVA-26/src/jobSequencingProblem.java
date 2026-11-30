
public class jobSequencingProblem {
	int find(int[] parent  , int x){
        if(parent[x] == x){
            return x;
        }
        return parent[x] = find(parent , parent[x]);
    }
	

  public ArrayList<Integer> jobSequencing2(int[] deadline, int[] profit) {
    // creatig a 2d array
    int[][] Jobs = new int[deadline.length][];
    int maxTime = 0;
    for (int i = 0; i < Jobs.length; i++) {
      Jobs[i] = new int[] {i + 1, profit[i], deadline[i]};
      maxTime = Math.max(maxTime, deadline[i]);
    }
    int maxProfit = 0;
    int jobsCount = 0;
    // sorting them out based on profit -> being greedy
    Arrays.sort(Jobs, (a, b) -> Integer.compare(b[1], a[1]));

    // optimisation using path compression and DSU(disjoint set union)
    int[] parent = new int[maxTime + 1];
    for (int i = 0; i < parent.length; i++) {
      parent[i] = i;
    }

    // int[] schedule = new int[maxTime + 1];
    
    for (int i = 0; i < Jobs.length; i++) {
      int jobDeadline = Jobs[i][2];

      int avaiableSlot = find(parent, jobDeadline);

      if (avaiableSlot > 0) {
        jobsCount++;
        maxProfit += Jobs[i][1];

        // Mark this slot occupied
        parent[avaiableSlot] = find(parent, avaiableSlot - 1);
      }
    }

    ArrayList<Integer> result = new ArrayList<>();
    result.add(jobsCount);
    result.add(maxProfit);

    return result;
  }
  
  
  public ArrayList<Integer> jobSequencing1(int[] deadline, int[] profit) {
	    // creatig a 2d array
	    int[][] Jobs = new int[deadline.length][];
	    int maxTime = 0;
	    for (int i = 0; i < Jobs.length; i++) {
	      Jobs[i] = new int[] {i+1, profit[i], deadline[i]};
	      maxTime = Math.max(maxTime , deadline[i]);
	    }
	    int maxProfit = 0;
	      int jobsCount = 0;
	    // sorting them out based on profit -> being greedy
	        Arrays.sort(Jobs , (a ,b) -> Integer.compare(b[1] , a[1]));
	        
	        int[] schedule = new int[maxTime + 1];
	        Arrays.fill(schedule , -1);
	    for(int i = 0  ;i < Jobs.length ; i++){
	      for (int j = Jobs[i][2]; j > 0; j--){
	        if (schedule[j] == -1) {
	          // available time slot
	          schedule[j] = Jobs[i][0];
	          maxProfit += Jobs[i][1];
	           jobsCount++;
	          break;
	        }
	      }
	    }
	  
	   
	    ArrayList<Integer> result = new ArrayList<>();
	    result.add(jobsCount);
	    result.add(maxProfit);
	    
	    return result;
	  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
