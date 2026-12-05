class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int num=x;
        if(x<0 || x%10==0 && x!=0){
            return false;
        }
        while(num>0){
            int d=num%10;
            rev=rev*10+d;
            num/=10;
        }
        return rev==x;
    }
}