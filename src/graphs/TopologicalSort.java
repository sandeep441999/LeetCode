package graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;

public class TopologicalSort {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        // int n = adj.size();
        // int[] indegree = new int[n];

        // for(int i=0; i<n; i++) {
        // for(int node : adj.get(i)) {
        // indegree[node]++;
        // }
        // }

        // ArrayDeque<Integer> q = new ArrayDeque<>();

        // for(int i=0; i<n; i++) {
        // if(indegree[i] == 0) {
        // q.offer(i);
        // }
        // }

        // ArrayList<Integer> res = new ArrayList<>();
        // // boolean[] visited = new boolean[n];
        // while(!q.isEmpty()) {
        // int node = q.poll();

        // res.add(node);
        // for(int nei : adj.get(node)) {
        // indegree[nei]--;
        // if(indegree[nei] == 0) {
        // q.offer(nei);
        // }
        // }
        // }

        // return res;

        int n = adj.size();

        boolean[] visited = new boolean[n];
        ArrayDeque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, visited, adj, st);
            }
        }

        ArrayList<Integer> res = new ArrayList<>();

        while (!st.isEmpty()) {
            res.add(st.pop());
        }
        return res;

    }

    public void dfs(int node, boolean[] visited, ArrayList<ArrayList<Integer>> adj, ArrayDeque<Integer> st) {
        visited[node] = true;
        for (int nei : adj.get(node)) {
            if (!visited[nei]) {
                dfs(nei, visited, adj, st);
            }
        }

        st.push(node);
    }
}
