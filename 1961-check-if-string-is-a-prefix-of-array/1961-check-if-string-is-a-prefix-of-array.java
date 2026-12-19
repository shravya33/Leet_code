class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String sen = "";
        boolean flag = false;
        for(int i=0; i<words.length; i++){
            sen+=words[i];
            if (sen.equals(s)){
                flag = true;
            }
        }
        return flag;
    }
}