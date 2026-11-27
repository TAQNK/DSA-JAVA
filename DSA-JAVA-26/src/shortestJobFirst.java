import java.util.Arrays;

public class shortestJobFirst {
	static int solve(int[] bt) {
        if(bt.length <= 1)return 0;
       Arrays.sort(bt);
       //sortng the tasks
        int waitingTime = 0 ;
           int sum = 0;
       for(int task  = 0  ; task < bt.length -1 ; task++){
            waitingTime += bt[task];
            sum += waitingTime;
       }

       return sum/bt.length ; 
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
