class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        int n=words.length;
        String ans="";
        for(int i=0;i<n;i++){
            int sum=0;
            StringBuilder word=new StringBuilder(words[i]);
            for(int j=0;j<word.length();j++){
                sum+=weights[word.charAt(j)-'a'];
            }
            ans+=((char)(96+26-(sum%26)));
        }
        return ans;
    }
}