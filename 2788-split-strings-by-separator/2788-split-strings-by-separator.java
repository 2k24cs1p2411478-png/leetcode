class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> ans = new ArrayList<>();
        for(int i = 0; i < words.size(); i++) {
            String str = "";
            for(int j = 0; j < words.get(i).length(); j++) {
                char ch = words.get(i).charAt(j);

                if(ch == separator) {
                    if(!str.isEmpty()) {
                        ans.add(str);
                        str = "";
                    }
                }
                else {
                    str += ch;
                }
            }
            if(!str.isEmpty()) {
                ans.add(str);
            }
        }
        return ans;
    }
}