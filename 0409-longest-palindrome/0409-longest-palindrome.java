class Solution {
    public int longestPalindrome(String s) {
        int count =0;
        HashSet<Character> set = new HashSet<>();
        for(int i =0;i<s.length();i++){
            if(set.contains(s.charAt(i))){
                    set.remove(s.charAt(i));
                    count += 2;
                }
            else{
                set.add(s.charAt(i));
            }
        }
        if(set.size() >= 1)
            return count + 1;
        return count;
    }
}