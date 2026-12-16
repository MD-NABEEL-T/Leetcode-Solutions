// Linear Search 
// class Solution {
//     public int func(int weights[],int cap){
//         int load=0;
//         int day=1;
//         for(int i=0;i<weights.length;i++){
//             if(load+weights[i]>cap){
//                 day++;
//                 load=weights[i];
//             }
//             else{
//                 load+=weights[i];
//             }
//         }
//         return day;
//     }

//     public int shipWithinDays(int[] weights, int days) {
//         int maxi=Integer.MIN_VALUE;
//         int atmaxCap=0;
//         for(int num:weights){
//             maxi=Math.max(maxi,num);
//             atmaxCap+=num;
//         }

//         for(int cap=maxi;cap<=atmaxCap;cap++){
//             int daysReq=func(weights,cap);
//             if(daysReq<=days)return cap;
//         }
//         return -1;

//     }
// }

// Binary Search

class Solution {
    public int func(int weights[],int cap){
        int load=0;
        int day=1;
        for(int i=0;i<weights.length;i++){
            if(load+weights[i]>cap){
                day++;
                load=weights[i];
            }
            else{
                load+=weights[i];
            }
        }
        return day;
    }

    public int shipWithinDays(int[] weights, int days) {
        int maxi=Integer.MIN_VALUE;
        int atmaxCap=0;
        for(int num:weights){
            // maxi=Math.max(maxi,num);
            if(maxi<num){maxi=num;}
            atmaxCap+=num;
        }

        // for(int cap=maxi;cap<=atmaxCap;cap++){
        //     int daysReq=func(weights,cap);
        //     if(daysReq<=days)return cap;
        // }
        int low=maxi;
        int high=atmaxCap;
        int result=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int daysReq=func(weights,mid);

            if(daysReq<=days){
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
