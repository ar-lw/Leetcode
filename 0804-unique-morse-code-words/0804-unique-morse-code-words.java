class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        int count=0;
        String[] l={".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        HashSet<String> set=new HashSet<>();
        for(String word:words){
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<word.length();i++){
                sb.append(l[word.charAt(i)-'a']);
            }
            if(set.add(sb.toString())){
                count++;
            }
        }
        return count;
    }
}