package PatternSlidingWindow.LargestSubArrayWithOnes;
//This approach time complexity is O(n) where it counts the number of 0 with in a window
//if the number of zeros with in a window > k then it will shrink it and at the end it will
//find the max length by comparing it with the current window length with the stored max length
public class ReplacingOnes {
    public static int findLength(int[] arr, int k){
        int zeroCount = 0;
        int maxLength = 0;
        int windowStart = 0;

        for(int windowEnd = 0; windowEnd < arr.length; windowEnd++) {
            if(arr[windowEnd] == 0) {
                zeroCount++;
            }
            //Shrinking the window size if zeroCount is > k
            while(zeroCount > k) {
                if(arr[windowStart] == 0) {
                    zeroCount--;
                }
                windowStart++;
            }

            maxLength = Math.max(maxLength,windowEnd-windowStart+1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        int findLength1 = findLength(new int[] {0, 1, 1, 0, 0, 0, 1, 1, 0, 1, 1}, 2);
        System.out.println(findLength1);
        int findLength2 = findLength(new int[] {0, 1, 0, 0, 1, 1, 0, 1, 1, 0, 0, 1, 1}, 3);
        System.out.println(findLength2);
    }
}
