class Solution {
    public boolean isValid(String word) {
        // Condition 1: Minimum of 3 characters
        if (word.length() < 3) {
            return false;
        }

        boolean hasVowel = false;
        boolean hasConsonant = false;

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            // Condition 2: Only digits and English letters (uppercase/lowercase)
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }

            // Check if character is a vowel or consonant
            if (Character.isLetter(c)) {
                char lowerC = Character.toLowerCase(c);
                if (lowerC == 'a' || lowerC == 'e' || lowerC == 'i' || lowerC == 'o' || lowerC == 'u') {
                    hasVowel = true;
                } else {
                    hasConsonant = true;
                }
            }
        }

        // Conditions 3 & 4: Must include at least one vowel and at least one consonant
        return hasVowel && hasConsonant;
    }
}