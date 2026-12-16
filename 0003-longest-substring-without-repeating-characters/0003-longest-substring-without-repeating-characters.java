class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set=new HashSet<>();
        int j=0;
        int max=0;
        for(int i=0;i<s.length();i++){
            char in=s.charAt(i);
            while(set.contains(in)){
                char out=s.charAt(j);
                set.remove(out);
                j++;
            }
            set.add(in);
            max=Math.max(max,i-j+1);
        }
        return max;
    }
}