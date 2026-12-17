// brute force by technosage mam
class Solution {
    public int findKthPositive(int[] arr, int k) {
        for(int i=0;i<arr.length;i++){
            int missingValue=arr[i]-(i+1);
            if(missingValue>=k){
                return i+k;
            }
        }
        // for edge cases like [1,2,3,4] the above loop wont workso
        int totalMissing=arr[arr.length-1]-arr.length;
        int remaining=k-totalMissing;
        return (arr[arr.length-1]+remaining);
    }
}