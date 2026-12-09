// class Solution {
//     public int func(int[] piles,int hourly){
//         int totalHours=0;
//         for(int i=0;i<piles.length;i++){
//             totalHours += (piles[i] + hourly - 1) / hourly;
//         }
//         return totalHours;
//     }
//     public int minEatingSpeed(int[] piles, int h) {
//         int max=Integer.MIN_VALUE;
//         for(int num:piles){
//             max=Math.max(max,num);
//         }
//         for(int i=1;i<=max;i++){
//             int reqtime= func(piles,i);
//             if(reqtime<=h){
//                 return i;
//             }

//         }
//         return -1;

//     }
// }

class Solution {
    int findMax(int[] piles){
        int max=Integer.MIN_VALUE;
        for(int num:piles){
            max=Math.max(max,num);
        }
        return max;
    }


    int func(int[] piles,int mid){
        int totalHours=0;
        for(int i=0;i<piles.length;i++){
            totalHours += Math.ceil((double)piles[i]/(double)mid);
        }
        return totalHours;
    }

    public int minEatingSpeed(int[] piles, int hourly){
        int max=findMax(piles);
        int low=1;
        int high=max;
        int ans=Integer.MAX_VALUE;
        while(low<=high){
            int mid=(low+high)/2;
            int totalHours=func(piles,mid);
            if(totalHours<=hourly){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }

        }
        return ans;
    }
}