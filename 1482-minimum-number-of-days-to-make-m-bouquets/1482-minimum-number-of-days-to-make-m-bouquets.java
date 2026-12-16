// Linear Search.
// class Solution {
//     public int minDays(int[] bloomDay, int m, int k) {
//         int maxi=Integer.MIN_VALUE;
//         int result=-1;
//         int m2=0;
//         if((long)bloomDay.length < (long)m*k){
//             return -1;
//         }
        
//         //find maxi
//         for(int i=0;i<bloomDay.length;i++){
//             maxi=Math.max(maxi,bloomDay[i]);
//         }

//         for(int i=1;i<=maxi;i++){
//             int sum=0;
             
//             for(int j=0;j<bloomDay.length;j++){
//                 int value=0;
//                 value+=(int)Math.ceil((double) bloomDay[j]/i);
//                 if(value==1){
//                     sum++;
//                     if(sum==k){
//                         sum=0;
//                         m2++;
//                     }
//                 }
//                 else{
//                     sum=0;
//                 }
//             }
//             if(m2==m){return i;}
//             else{m2=0;}
//         }
//         return result;
//     }
// }


// Binary Search.
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int maxi=Integer.MIN_VALUE;
        int mini=Integer.MAX_VALUE;
        int m2=0;
        int result=-1;

        if((long)bloomDay.length<(long)m*k){
            return -1;
        }

        for(int i=0;i<bloomDay.length;i++){
            maxi=Math.max(maxi,bloomDay[i]);
            mini=Math.min(mini,bloomDay[i]);
        }
        
        int low=mini;
        int high=maxi;
        while(low<=high){
            int mid=low+(high-low)/2;
            int sum=0;
            for(int j=0;j<bloomDay.length;j++){
                // value+=Math.ceil((double) bloomDay[j]/mid);
                
                if(bloomDay[j]<=mid){
                    sum++;
                    if(sum==k){
                        sum=0;
                        m2++;
                    }
                    
                }
                else{
                    sum=0;
                }
            }
            if(m2>=m){
                result=mid;
                high=mid-1;
                m2=0;
            }
            else{
                low=mid+1;
                m2=0;
            }
            
        }

        return result;

    }
}