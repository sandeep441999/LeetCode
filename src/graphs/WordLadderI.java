package graphs;

import java.util.HashSet;
import java.util.List;

record Pair(String word, int len) {
};

public class WordLadderI {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        // ArrayDeque<Pair> q = new ArrayDeque<>();
        // q.offer(new Pair(beginWord, 1));

        // Set<String> set = new HashSet<>(wordList);
        // set.remove(beginWord);
        int wl = endWord.length();

        // while(!q.isEmpty()) {
        // int size = q.size();
        // for(int i=0; i<size; i++) {
        // Pair pair = q.poll();
        // String prev = pair.word();
        // int len = pair.len();

        // if(prev.equals(endWord)) return len;

        // for(int j=0; j<wl; j++) {
        // char[] word = prev.toCharArray();
        // for(char c = 'a'; c<='z'; c++) {
        // word[j] = c;
        // String next = new String(word);
        // if(set.remove(next)) {
        // q.offer(new Pair(next, len+1));
        // }
        // }
        // }
        // }
        // }

        // return 0;

        HashSet<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord))
            return 0;
        HashSet<String> beginSet = new HashSet<>();
        HashSet<String> endSet = new HashSet<>();
        beginSet.add(beginWord);
        endSet.add(endWord);
        int len = 1;
        dict.remove(beginWord);
        dict.remove(endWord);

        while (!beginSet.isEmpty() && !endSet.isEmpty()) {
            if (beginSet.size() > endSet.size()) {
                HashSet<String> temp = beginSet;
                beginSet = endSet;
                endSet = temp;
            }

            HashSet<String> nextSet = new HashSet<>();

            for (String w : beginSet) {
                for (int j = 0; j < wl; j++) {
                    char[] word = w.toCharArray();
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == w.charAt(j))
                            continue;
                        word[j] = c;
                        String next = new String(word);
                        if (endSet.contains(next))
                            return len + 1;
                        if (dict.remove(next)) {
                            nextSet.add(next);
                        }
                    }
                }

            }
            beginSet = nextSet;
            len++;
        }

        return 0;
    }
}
