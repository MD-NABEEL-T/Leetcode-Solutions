class Solution {
    public boolean check(int[] nums) {
        int breakpoints=0;
        for(int i=0;i<nums.length;i++){
            if(i==nums.length-1 && nums[i]>nums[0]){
                breakpoints++;
            }
            else if(i<nums.length-1 && nums[i]>nums[i+1]){
                breakpoints++;
            }
        }
        if(breakpoints<2){
            return true;
        }
        else{
            return false;
        }
    }
}