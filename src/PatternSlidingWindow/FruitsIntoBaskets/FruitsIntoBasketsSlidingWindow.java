package PatternSlidingWindow.FruitsIntoBaskets;

import java.util.*;
//The time complexity for this algo is n , where we store characters and the count
//inside hashmap and when the size of the hash map > 2 (number of buckets) the while loop will execute
//until the size is < 2 and maxFruits will be calculated alongside
public class FruitsIntoBasketsSlidingWindow {

    public static int findMaxFruits(char[] arr) {
        int maxFruits = 0, windowLeft = 0;
        Map<Character, Integer> characterFrequencyMap = new HashMap<>();

        for(int windowRight = 0; windowRight < arr.length; windowRight ++) {
            char rightChar = arr[windowRight];
            characterFrequencyMap.put(rightChar, characterFrequencyMap.getOrDefault(rightChar,0)+1);

            while (characterFrequencyMap.size() > 2) {
                characterFrequencyMap.put(arr[windowLeft],characterFrequencyMap.get(arr[windowLeft]) - 1);

                if(characterFrequencyMap.get(arr[windowLeft]) <= 0) {
                    characterFrequencyMap.remove(arr[windowLeft]);
                }

                windowLeft++;
            }

            maxFruits = Math.max(maxFruits, windowRight - windowLeft + 1);
        }

        return maxFruits;
    }

    public static void main(String[] args) {
        int result = findMaxFruits(new char[] {'A', 'B', 'C', 'A', 'C'});
        System.out.println(result);
        int result2 = findMaxFruits(new char[] {'A', 'B', 'C', 'B', 'B', 'C'});
        System.out.println(result2);
    }
}
