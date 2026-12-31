class Solution {
    public int findCenter(int[][] edges) {
        int a1=edges[0][0];
        int a2=edges[0][1];
        int a3=edges[1][0];
        int a4=edges[1][1];
        if(a1==a3 ||a1==a4){
            return a1;
        }
        return a2;
    }
}