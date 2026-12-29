class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int arr[]=new int[125];
        for(int i=0;i<word.length();i++){
            arr[(int)word.charAt(i)]++;
        }
        // for(int i=0;i<25;i++){
        //    System.out.print(arr['a'+i]);
        // }
        int ans=0;
        for(int i=0;i<chars.length();i++){
            if(limits[i]>arr[chars.charAt(i)]){
                ans+=arr[chars.charAt(i)];
                arr[chars.charAt(i)]=0;
            }
            else{
                ans+=limits[i];
                limits[i]-=arr[chars.charAt(i)];
            }
        }
        return ans;
    }
}