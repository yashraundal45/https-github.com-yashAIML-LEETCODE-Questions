class Solution {

    public boolean isPossible(int[] weights, int days, int mid){
       int day =1;
        int sum =0;

       for(int i=0; i<weights.length; i++){
        if(sum+weights[i]<= mid){
            sum+= weights[i];
        }
        else{
            day++;
            sum = weights[i];
        }
       } 

       return day<=days;


    }
    public int shipWithinDays(int[] weights, int days) {
        int low =0;
        int high =0;
        int max =-1;

        for(int i=0; i<weights.length; i++){
            high+=weights[i];

            if(weights[i]>low){
                low = weights[i];
            }
        }
int ans =-1;
        while(low<=high){
        int mid = low+(high-low)/2;

        if(isPossible(weights, days, mid)){
           ans = mid;
           high = mid-1;
        }
        else{
            low= mid+1;
        }
        }

        return ans;
    
    }
}