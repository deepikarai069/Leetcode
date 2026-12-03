
import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];
        char[] ans = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> indexes = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, graph, visited, indexes, s);

                for (int idx : indexes) {
                    chars.add(s.charAt(idx));
                }

                Collections.sort(indexes);
                Collections.sort(chars);

                for (int j = 0; j < indexes.size(); j++) {
                    ans[indexes.get(j)] = chars.get(j);
                }
            }
        }

        return new String(ans);
    }

    private void dfs(int node, List<Integer>[] graph,
                     boolean[] visited, List<Integer> indexes, String s) {

        visited[node] = true;
        indexes.add(node);

        for (int next : graph[node]) {
            if (!visited[next]) {
                dfs(next, graph, visited, indexes, s);
            }
        }
    }
}
