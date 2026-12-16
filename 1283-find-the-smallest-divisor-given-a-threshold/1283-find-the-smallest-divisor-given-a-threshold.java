// 4.3 , -4.3
// floor Moves down (toward -∞) 4, -5
// ceil Moves up (toward +∞) 5 ,-4

// in this problem we consider ceil value
// 4.3 , -4.3
// floor Moves down (toward -∞) 4, -5
// ceil Moves up (toward +∞) 5 ,-4

// in this problem we consider ceil value
// 4.3 , -4.3
// floor Moves down (toward -∞) 4, -5
// ceil Moves up (toward +∞) 5 ,-4

// in this problem we consider ceil value


class Solution {
    public int smallestDivisor(int[] arr, int threshold) {
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            maxi=Math.max(maxi,arr[i]);
        }

        int low=1;
        int high=maxi;
        int result=-1;

        while(low<=high){
            int mid= low + (high-low)/2;

            int sum=0;
            for(int j=0;j<arr.length;j++){
                sum+=Math.ceil((double)arr[j]/(double)mid);
                if(sum>threshold){
                    break;
                }
            }
            if(sum<=threshold){
                result=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return result;
    }
}