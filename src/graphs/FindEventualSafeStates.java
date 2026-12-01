package graphs;

import java.util.ArrayList;
import java.util.List;

public class FindEventualSafeStates {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<Integer> res = new ArrayList<>();
        boolean[] visited = new boolean[n];
        boolean[] pathVis = new boolean[n];
        boolean[] check = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(graph, i, pathVis, visited, check);
            }
        }

        for (int i = 0; i < n; i++) {
            if (check[i])
                res.add(i);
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
