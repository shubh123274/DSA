public class Solution {
    public void dfs(int[][] s, int[] visited, int i) {

        for (int j = 0; j < s.length; j++) {
            if (s[i][j] == 1 && visited[j] == 0) {

                visited[j] = 1;
                dfs(s, visited, j);
            }
        }
    }
    public int findCircleNum(int[][] s) {
        int[] visited = new int[s.length];
        int count = 0;

        for (int i = 0; i < s.length; i++) {
            if (visited[i] == 0) {
                
                dfs(s, visited, i);
                count++;
            }
        }
        return count;
    }
}