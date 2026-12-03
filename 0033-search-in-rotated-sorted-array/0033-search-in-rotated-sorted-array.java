class Solution {
    public int search(int[] nums, int target) {
        // brute solution = Linear search
        
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]==target){
        //         return i;
        //     }
        // }
        // return -1;

        //opitmal and only solution for this is binary search 

        // 1, check if left half is sorted if yes then check if the element lies in between low and mid if it does not lie there go to right 
        // 2 else right half is sorted then check if the element lies in between mid adn high if it does not lie there go to left 
        int low=0;
        int high=nums.length-1;

        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]==target){
                return mid;
            }
            
            // if left is sorted 
            if(nums[low]<=nums[mid]){
                if(target>=nums[low] && target<=nums[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }

            // if right is sorted
            else{
                if(target>=nums[mid] && target<=nums[high]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        return -1;
    }
}