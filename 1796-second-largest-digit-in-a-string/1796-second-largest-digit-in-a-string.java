class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        for (char ch : s.toCharArray()) {
            char value = ch;

            if (value < '0' || value > '9') {
                continue;
            }

            int digit = value - '0';

            if (digit > first) {
                second = first;
                first = digit;
            } 
            else if (digit > second && digit != first) {
                second = digit;
            }
        }

        return second;
    }
}