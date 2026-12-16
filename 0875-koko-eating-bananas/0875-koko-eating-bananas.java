// Linear Search
// class Solution{
//     public int minEatingSpeed(int[] piles, int hourly){
//         int maxi=Integer.MIN_VALUE;
//         for(int i=0;i<piles.length;i++){
//             maxi=Math.max(maxi,piles[i]);
//         }

//         for(int i=1;i<=maxi;i++){
//             int sum=0;
//             for(int j=0;j<piles.length;j++){
//                 sum+=Math.ceil((double) piles[j]/i);

//             }
//             if(sum<=hourly){return i;}
//         }
//         return -1;
//     }
// }


// Binary Search 
class Solution{
    public int minEatingSpeed(int[] piles, int hourly){
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            maxi=Math.max(maxi,piles[i]);
        }

        int low=1;
        int high=maxi;
        int result=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int sum=0;

            for(int j=0;j<piles.length;j++){
                sum+=Math.ceil((double) piles[j]/mid);
            }
            if(sum<=hourly){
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
