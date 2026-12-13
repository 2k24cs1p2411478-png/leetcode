class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] arr = s.toCharArray();
        int sum = 0;

        for(int i = shifts.length - 1; i >= 0; i--) {
            sum = (sum + shifts[i]) % 26;

            int ch = arr[i] - 'a';
            int newchar = (ch + sum) % 26;

            arr[i] = (char)('a' + newchar);
        }

        return new String(arr);
    }
}