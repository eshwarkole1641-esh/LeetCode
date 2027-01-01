class Solution {
    public static boolean checkSelfDividing(int n){
          int x=n;
          while(n>0){
            int rem=n%10;
            if(rem==0)return false;
            if(x%rem!=0){
                return false;
            }
            n=n/10;
          }
          return true;
    }
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer>list=new ArrayList<>();
        for(int i=left;i<=right;i++){
            int value=i;
            if(checkSelfDividing(value)){
                 list.add(value);
            }
        }
        return list;
    }
}