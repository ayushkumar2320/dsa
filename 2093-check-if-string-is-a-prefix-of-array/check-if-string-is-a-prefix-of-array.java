class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int a=s.length();
        int b=words.length;
        int i=0;
        int j=0;
        while(i<a && j<b){
            for(int k = 0; k < words[j].length(); k++){
                if(i >= a || s.charAt(i) != words[j].charAt(k)) 
                     return false;
                i++;
            }
            j++;
        }
        return i==a;
    }
}