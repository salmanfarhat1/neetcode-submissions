class Solution {
    public int mySqrt(int x) {
        int left = 0; 
        int right = x; 
        int closest = -100; 

        while(left <= right){
            int mid = left + (right - left)/2;
            int sqr = mid * mid; 
            if(x - sqr < x - closest )
                    closest = mid;
            if(sqr  == x  ){
                return mid;
            }
            else if(sqr < x ){
                left = mid + 1; 
            }
            else{
                right = mid - 1; 
            }
        }
        return closest; 

    }
}