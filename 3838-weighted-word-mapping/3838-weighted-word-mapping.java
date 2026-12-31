class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        int n=words.length;
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            int sum=0;
            StringBuilder word=new StringBuilder(words[i]);
            for(int j=0;j<word.length();j++){
                sum+=weights[word.charAt(j)-'a'];
            }
            ans.append(((char)(96+26-(sum%26))));
        }
        return ans.toString();
    }
}