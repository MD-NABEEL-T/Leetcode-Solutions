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
        int low=0;
        int high=nums.length-1;
        int answer=nums.length;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>=target){
                answer=mid;
                high=mid-1;
            }
            else {
                low=mid+1;
            }
        }
        return answer;
    }
}

// npx modern-web-guidance@latest install
