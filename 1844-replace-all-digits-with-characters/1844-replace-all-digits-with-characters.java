class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        for(int i = 1;i<n;i=i+2){
            int ch = arr[i] - '0';
            char newchar = (char)(arr[i - 1] + ch);
             arr[i] = newchar;  

        }
        return new String(arr);

    }
}