class Solution {
    public int mySqrt(int x) {
        // brute 
        // typecasting into int because the sqrt() returns double datatype 
        // int result=(int)Math.sqrt(x);
        // return result;

        // int result=1;
        // for(int i=1;i*i<=x;i++){

        //     if(i*i<=x){
        //         result=i;
        //     }
        // }
        // return result;

        int ans=0;
        long low=1;
        long high=x;
        while(low<=high){
            long mid=(low+high)/2L;
            if(mid*mid <= x){
                ans=(int)mid;
                low=mid+1;
            }
            else {
                high=mid-1;
            }
        }
        return ans;
    }
}
// on 06/12/26 i will submit this and also write in note