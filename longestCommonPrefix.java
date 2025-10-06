
class Solution {
    public String longestCommonPrefix(String[] strs) {
        // Handle edge cases: empty array or null input
        if (strs == null || strs.length == 0) {
            return "";
        }

        // Initialize a StringBuilder for the result
        StringBuilder result = new StringBuilder();

        // Sort the array to bring lexicographically smallest and largest strings to the ends
        Arrays.sort(strs);

        // Extract the first and last strings after sorting
        char[] first = strs[0].toCharArray();
        char[] last = strs[strs.length - 1].toCharArray();

        // Compare characters of the first and last strings
        for (int i = 0; i < first.length && i < last.length; i++) {
            if (first[i] != last[i]) {
                break;
            }
            result.append(first[i]);
        }

        // Return the result as a string
        return result.toString();
    }
}
