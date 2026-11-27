
public class lemonadeChangeGreeedy {
	public boolean lemonadeChange(int[] bills) {
        int five = 0 , ten = 0  ;
        for(int bill : bills){
            if(bill == 5){
                // five
                five++;
            }else if (bill == 10){
                // ten
                ten++;
                if(five > 0){
                    five--;
                }else{
                    return false;
                }
            }else{
                // twenty
                if(five > 0 && ten > 0){
                    five --;
                    ten --;
                }
                else if(five >= 3){
                    five -= 3;
                }
                else{
                    return false;
                }
            }
        }
        return true;
    }
}
