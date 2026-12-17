// brute force by technosage mam
// class Solution {
//     public int findKthPositive(int[] arr, int k) {
//         for(int i=0;i<arr.length;i++){
//             int missingValue=arr[i]-(i+1);
//             if(missingValue>=k){
//                 return i+k;
//             }
//         }
//         // for edge cases like [1,2,3,4] the above loop wont workso
//         int totalMissing=arr[arr.length-1]-arr.length;
//         int remaining=k-totalMissing;
//         return (arr[arr.length-1]+remaining);
//     }
// }

class Solution {
    public int findKthPositive(int[] arr, int k) {
        int low = 0;
        int high = arr.length - 1;

        while(low<=high){
            int mid=low+(high-low)/2;
            int missingNumber=arr[mid]-(mid+1);
            // move forward 
            if(missingNumber<k) low=mid+1;
            // else backward
            else high=mid-1;
        }
        // once the loop ends return low+k 
        return low+k;
    }
}
