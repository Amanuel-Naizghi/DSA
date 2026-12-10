package PatternSlidingWindow.LongestSubStringLength;

import java.util.HashMap;
import java.util.Map;
//The time complexity for this algo is n , where we store characters and their index
// on hashmap and when a character appears again we will slide the window to the farest
// right side where the character appears

public class LongestSubStringLengthSlidingWindow {

    public static int findLongestSubStringLength (String str) {
        int maxLength = 0, windowLeft = 0;
        Map<Character, Integer> characterFrequencyMap = new HashMap<>();

        for(int windowRight = 0; windowRight < str.length();windowRight++) {
            char currentChar = str.charAt(windowRight);

            if(characterFrequencyMap.containsKey(currentChar)){
                windowLeft = Math.max(windowLeft, characterFrequencyMap.get(currentChar)+1);
            }

            characterFrequencyMap.put(currentChar,windowRight);

            maxLength = Math.max(maxLength, windowRight-windowLeft+1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        int result = findLongestSubStringLength("aabccbb");
        System.out.println(result);
        int result1 = findLongestSubStringLength("abbbb");
        System.out.println(result1);
        int result2 = findLongestSubStringLength("abccde");
        System.out.println(result2);
    }
}
