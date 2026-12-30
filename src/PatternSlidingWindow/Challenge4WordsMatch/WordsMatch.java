package PatternSlidingWindow.Challenge4WordsMatch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
//The time complexity of this algo is nxmxk where n is string length m number of words
//and k is length of each word. The solution have two loops the outer loop is for moving
//one character at a time, and the inner loop is for moving word length at a time to extract
//the words of the current window
public class WordsMatch {

    public static List<Integer> findWordsMatch(String str, String[] words) {
        List<Integer> resultIndices = new ArrayList<>();

        if (words.length == 0 || words[0].isEmpty())
            return resultIndices;


        Map<String, Integer> wordsFrequency = new HashMap<>();
        Map<String, Integer> seenFrequency = new HashMap<>();
        int wordLength = words[0].length();
        int wordCount = words.length;
        int windowSize = wordCount * wordLength;

        for(String word:words) {
            wordsFrequency.put(word,wordsFrequency.getOrDefault(word,0)+1);
        }

        for (int i = 0; i <= str.length() - windowSize; i++) {
            for (int j = i; j < i + windowSize; j += wordLength) {
                String word = str.substring(j, j + wordLength);
                seenFrequency.put(word, seenFrequency.getOrDefault(word, 0) + 1);
            }

            if (wordsFrequency.equals(seenFrequency)) {
                resultIndices.add(i);
            }

            seenFrequency.clear();
        }

        return resultIndices;
    }

    public static void main(String[] args){
        List<Integer> result1 = findWordsMatch("catfoxcat", new String[] {"cat", "fox"});
        System.out.println(result1);
        List<Integer> result2 = findWordsMatch("catcatfoxfox", new String[] {"cat", "fox"});
        System.out.println(result2);
    }
}
