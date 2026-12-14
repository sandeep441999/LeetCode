package graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class WordLadderII {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set = new HashSet<>(wordList);
        set.remove(beginWord);
        List<List<String>> res = new ArrayList<>();
        if (!set.contains(endWord))
            return res;
        // ArrayDeque<List<String>> q = new ArrayDeque<>();
        // List<String> ls = new ArrayList<>();
        // ls.add(beginWord);
        // q.offer(ls);
        // int len = 1;
        // int wl = beginWord.length();
        // int ans = len;

        // while(!q.isEmpty()) {
        // int size = q.size();
        // Set<String> rem = new HashSet<>();
        // for(int i=0; i<size; i++) {
        // List<String> cur = q.poll();
        // String prev = cur.get(cur.size()-1);
        // if(prev.equals(endWord)) {
        // res.add(cur);
        // continue;
        // }
        // for(int j=0; j<wl; j++) {
        // char[] word = prev.toCharArray();
        // for(char c='a';c<='z'; c++) {
        // if(prev.charAt(j) == c) continue;
        // word[j] = c;
        // String next = new String(word);

        // if(set.contains(next)) {
        // rem.add(next);

        // List<String> path = new ArrayList<>(cur);
        // path.add(next);
        // q.offer(path);
        // }
        // }
        // }
        // }

        // if(!res.isEmpty()) return res;

        // for(String w: rem) {
        // set.remove(w);
        // }
        // len++;

        // }

        // return res;
        ArrayDeque<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        Map<String, List<String>> map = new HashMap<>();
        boolean found = false;
        int wl = beginWord.length();

        while (!q.isEmpty() && !found) {
            int size = q.size();
            HashSet<String> rem = new HashSet<>();
            for (int i = 0; i < size; i++) {
                String prev = q.poll();
                char[] word = prev.toCharArray();
                for (int j = 0; j < wl; j++) {
                    char original = word[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original)
                            continue;
                        word[j] = c;
                        String next = new String(word);
                        if (set.contains(next)) {
                            map.computeIfAbsent(next, k -> new ArrayList<>()).add(prev);
                            if (rem.add(next)) {
                                q.offer(next);
                            }
                            if (next.equals(endWord)) {
                                found = true;
                            }
                        }
                    }
                    word[j] = original;
                }
            }
            set.removeAll(rem);
        }

        if (!found)
            return res;

        ArrayDeque<String> path = new ArrayDeque<>();
        path.offer(endWord);

        dfs(endWord, beginWord, path, map, res);

        return res;
    }

    public void dfs(String cur, String beginWord, ArrayDeque<String> path, Map<String, List<String>> parents,
            List<List<String>> res) {
        if (cur.equals(beginWord)) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (String parent : parents.get(cur)) {
            path.addFirst(parent);
            dfs(parent, beginWord, path, parents, res);
            path.removeFirst();
        }
    }
}
