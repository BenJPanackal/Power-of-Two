class Solution {
    public boolean isPowerOfTwo(int n) {
        double x = n;
        if(n == 1){
            return true;
        } else if(n % 2 == 0){
            if(Math.log10(x) / Math.log10(2) % 1 == 0){
                return true;
            }
        }
        else{
            return false;
        }
        return false;
    }
}
