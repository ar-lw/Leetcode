class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int secMax=-1;
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
                int num=ch-'0';
                if(num>max){
                    secMax=max;
                    max=num;
                }
                else if(num>secMax && num<max){
                    secMax=num;
                }
            }
        }
        return (max==secMax)? -1:secMax;

    }
}