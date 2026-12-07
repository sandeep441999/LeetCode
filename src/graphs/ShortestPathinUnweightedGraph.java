package graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;

public class ShortestPathinUnweightedGraph {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        // code here
        int n = adj.size();
        // ArrayDeque<int[]> q = new ArrayDeque<>();
        ArrayDeque<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n];

        // q.offer(new int[]{src, 0});
        q.offer(src);
        int len = 0;
        visited[src] = true;

        while (!q.isEmpty()) {
            int size = q.size();
            len++;
            for (int i = 0; i < size; i++) {
                // int[] node = q.poll();
                // int u = node[0];
                // int d = node[1];
                int node = q.poll();
                if (node == dest)
                    return len - 1;
                for (int nei : adj.get(node)) {
                    if (!visited[nei]) {
                        visited[nei] = true;
                        q.offer(nei);
                    }
                }
            }
        }

        return -1;
    }
}
