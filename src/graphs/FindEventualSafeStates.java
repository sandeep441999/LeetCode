package graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class FindEventualSafeStates {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        // List<Integer> res = new ArrayList<>();
        // boolean[] visited = new boolean[n];
        // boolean[] pathVis = new boolean[n];
        // boolean[] check = new boolean[n];
        // for(int i=0; i<n; i++) {
        // if(!visited[i]) {
        // dfs(graph, i, pathVis, visited, check);
        // }
        // }

        // for(int i=0; i<n; i++) {
        // if(check[i]) res.add(i);
        // }

        // return res;

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < graph[i].length; j++) {
                adj.get(graph[i][j]).add(i);
                indegree[i]++;
            }
        }

        ArrayDeque<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> res = new ArrayList<>();
        boolean[] check = new boolean[n];

        while (!q.isEmpty()) {
            int node = q.poll();
            // res.add(node);
            check[node] = true;
            for (int nei : adj.get(node)) {
                indegree[nei]--;
                if (indegree[nei] == 0) {
                    q.offer(nei);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            if (check[i]) {
                res.add(i);
            }
        }

        return res;
    }

    public boolean dfs(int[][] graph, int node, boolean[] pathVis, boolean[] visited, boolean[] check) {
        visited[node] = true;
        pathVis[node] = true;

        for (int nei : graph[node]) {
            if (!visited[nei]) {
                if (dfs(graph, nei, pathVis, visited, check))
                    return true;
            } else {
                if (pathVis[nei])
                    return true;
            }
        }

        pathVis[node] = false;
        check[node] = true;
        return false;
    }
}
