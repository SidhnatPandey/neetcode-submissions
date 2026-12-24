class Solution {
    private static final char DELIMITER = '#';

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append(DELIMITER).append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        
        while (i < str.length()) {
            int j = i;
            // Find the delimiter to get the length of the next string
            while (str.charAt(j) != DELIMITER) {
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            
            // Move past the delimiter and extract the exact substring
            i = j + 1;
            result.add(str.substring(i, i + length));
            
            // Advance pointer to the start of the next encoded chunk
            i += length;
        }
        
        return result;
    }
}