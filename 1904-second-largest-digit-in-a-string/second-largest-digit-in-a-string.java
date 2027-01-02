class Solution {
    public int secondHighest(String s) {
        char first = 0, second = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                if (c > first) {
                    second = first;
                    first = c;
                } else if (c > second && c < first) {
                    second = c;
                }
            }
        }
        if (second == 0) {
            return -1;
        } else {
            return Character.getNumericValue(second);
        }
    }
}