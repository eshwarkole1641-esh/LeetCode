class Solution {
    public int maxLevel(int x, int f, int s, int t) {
        int value=0;
        if(x<70){
            int required=(70-x)*f;
            if(required<=t){
                x=70;
                t-=required;
            }
            else{
                return Math.min(100,x+(t/f));
            }
        } 
        x+=t/s;
        return Math.min(100,x);
        


    }
}