
public class MinNumberOfPlatforms {
	 public int minPlatform(int arr[], int dep[]) {

	     Arrays.sort(arr);
	     Arrays.sort(dep);

	     int i = 0;
	     int j = 0;

	     int currentPlatforms = 0;
	     int maxPlatforms = 0;
	    
	    while(i < arr.length && j < dep.length){
	        
	        if(arr[i] <= dep[j]){
	            currentPlatforms++;
	            i++;
	        }else{
	            currentPlatforms--;
	            j++;
	        }
	        maxPlatforms = Math.max(maxPlatforms , currentPlatforms);
	    }
	    return maxPlatforms;
	}
}
