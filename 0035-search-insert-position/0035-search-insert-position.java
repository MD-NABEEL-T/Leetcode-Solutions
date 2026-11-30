// Linear Search
// class Solution {
//     public int searchInsert(int[] nums, int target) {
//         int i=0;
//         int n=nums.length;
//         while(i<n-1){
//             if(n==1){
//                 if(target>nums[0]){
//                     return 1;
//                 }
//                 else{
//                     return 0;
//                 }
//             }
//             if(nums[i]<target && target<=nums[i+1]){
//                 return i+1;
//             }
//             i++;
//         }
//         if(target>nums[n-1]){
//             return n;
//         }
//         return 0;
//     }
// }

// Binary Search
class Solution {
    public int searchInsert(int[] nums, int target) {
        int left=0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(target< nums[mid]){
                right=mid-1;
            }
            else if(target > nums[mid]){
                left=mid+1;
            }
        }
        return left;
    }
}