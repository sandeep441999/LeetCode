package topologicalsort;

import java.util.ArrayDeque;
import java.util.ArrayList;
// import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
// import java.util.Map;
import java.util.Set;

public class AlienDictionary {
    // public String foreignDictionary(String[] words) {
    // Map<Character, Set<Character>> adj = new HashMap<>();
    // Map<Character, Integer> indegree = new HashMap<>();
    // for (String word : words) {
    // for (char c : word.toCharArray()) {
    // adj.putIfAbsent(c, new HashSet<>());
    // indegree.putIfAbsent(c, 0);
    // }
    // }

    // for (int i = 0; i < words.length - 1; i++) {
    // String s1 = words[i];
    // String s2 = words[i + 1];

    // int len = Math.min(s1.length(), s2.length());
    // if ((s1.length() > s2.length()) &&
    // (s1.substring(0, len).equals(s2.substring(0, len))))
    // return "";

    // for (int j = 0; j < len; j++) {
    // char u = s1.charAt(j);
    // char v = s2.charAt(j);
    // if (u != v) {
    // if (adj.get(u).add(v)) {
    // indegree.put(v, indegree.get(v) + 1);
    // }
    // break;
    // }
    // }
    // }

    // ArrayDeque<Character> q = new ArrayDeque<>();

    // for (Character k : indegree.keySet()) {
    // if (indegree.get(k) == 0) {
    // q.offer(k);
    // }
    // }

    // StringBuilder sb = new StringBuilder();

    // while (!q.isEmpty()) {
    // Character c = q.poll();
    // sb.append(c);

    // for (Character val : adj.get(c)) {
    // indegree.put(val, indegree.get(val) - 1);
    // if (indegree.get(val) == 0)
    // q.offer(val);
    // }
    // }

    // if (sb.length() < indegree.size())
    // return "";
    // return sb.toString();
    // }
    public String findOrder(String[] words) {
        // code here
        Set<Character> set = new HashSet<>();
        int n = words.length;
        List<Set<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            adj.add(new HashSet<>());
        }

        int[] indegree = new int[26];

        for (String s : words) {
            for (char c : s.toCharArray()) {
                set.add(c);
            }
        }

        for (int i = 1; i < n; i++) {
            String s1 = words[i - 1];
            String s2 = words[i];
            int idx = f(s1, s2);
            if (idx == -1)
                return "";
            else if (idx == Math.max(s1.length(), s2.length()))
                continue;
            else {
                int c1 = s1.charAt(idx) - 'a';
                int c2 = s2.charAt(idx) - 'a';
                if (adj.get(c1).add(c2)) {
                    indegree[c2]++;
                }
            }
        }

        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (char c : set) {
            if (indegree[c - 'a'] == 0) {
                q.offer(c - 'a');
            }
        }
        StringBuilder str = new StringBuilder();
        while (!q.isEmpty()) {
            int node = q.poll();
            str.append((char) ('a' + node));
            for (int nei : adj.get(node)) {
                indegree[nei]--;
                if (indegree[nei] == 0) {
                    q.offer(nei);
                }
            }
        }

        return str.length() == set.size() ? str.toString() : "";

    }

    public int f(String s1, String s2) {
        if (s1.length() > s2.length() && s1.substring(0, s2.length()).equals(s2)) {
            return -1;
        }
        int n = Math.min(s1.length(), s2.length());

        for (int i = 0; i < n; i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return i;
            }
        }
        return Math.max(s1.length(), s2.length());
    }
}
