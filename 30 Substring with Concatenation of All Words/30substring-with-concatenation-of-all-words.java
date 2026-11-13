import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0 || s.length() == 0) {
            return result;
        }

        int wordLen = words[0].length();
        int numWords = words.length;
        int totalLen = wordLen * numWords;
        int sLen = s.length();

        if (sLen < totalLen) {
            return result;
        }

        // Count frequencies of all words in the words array
        Map<String, Integer> wordCountMap = new HashMap<>();
        for (String word : words) {
            wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
        }

        // Iterate through each possible offset to handle all window alignments
        for (int i = 0; i < wordLen; i++) {
            Map<String, Integer> seenWords = new HashMap<>();
            int left = i, count = 0;

            for (int right = i; right <= sLen - wordLen; right += wordLen) {
                String subWord = s.substring(right, right + wordLen);

                // Check if the word is valid
                if (wordCountMap.containsKey(subWord)) {
                    seenWords.put(subWord, seenWords.getOrDefault(subWord, 0) + 1);
                    count++;

                    // If we have more occurrences of subWord than allowed, shrink the window from the left
                    while (seenWords.get(subWord) > wordCountMap.get(subWord)) {
                        String leftWord = s.substring(left, left + wordLen);
                        seenWords.put(leftWord, seenWords.get(leftWord) - 1);
                        left += wordLen;
                        count--;
                    }

                    // If the valid word count matches the total number of words, we found a starting index
                    if (count == numWords) {
                        result.add(left);
                        // Shift window to search for the next match
                        String leftWord = s.substring(left, left + wordLen);
                        seenWords.put(leftWord, seenWords.get(leftWord) - 1);
                        left += wordLen;
                        count--;
                    }
                } else {
                    // Reset the window if we encounter an invalid word
                    seenWords.clear();
                    count = 0;
                    left = right + wordLen;
                }
            }
        }

        return result;
    }
}