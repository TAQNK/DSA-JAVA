
public class maxPopulationInAYear {
	 public int maximumPopulation(int[][] logs) {
	        // logs[i] -> [birthyear , deathyear]
	        // no of people of year x -> no of people alive 
	        // ith person only counted when if x is in [birth , death-1]
	        // if death[i] -> x then not counted

	      
	    int n = logs.length;

	    int[] birth = new int[n];
	    int[] death = new int[n];

	    for (int i = 0; i < n; i++) {
	        birth[i] = logs[i][0];
	        death[i] = logs[i][1];
	    }

	    Arrays.sort(birth);
	    Arrays.sort(death);

	    int i = 0;
	    int j = 0;

	    int currentAlive = 0;
	    int maxPeople = 0;
	    int maxYear = 0;

	    while (i < n) {

	        if (birth[i] < death[j]) {

	            currentAlive++;
	            i++;

	        } else {

	            currentAlive--;
	            j++;

	        }
	        if(currentAlive > maxPeople){
	            maxPeople = currentAlive;
	            maxYear = birth[i-1];
	        }
	    }

	    return maxYear;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
