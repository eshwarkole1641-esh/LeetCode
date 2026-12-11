class Solution {
    public String modifyString(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        if(n>1){
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='?'){
                for(int j=0;j<26;j++){
                    if(i==0){
                        if(s.charAt(i+1)!='a'+j){
                            sb.append((char)('a'+j));
                            break;
                        }
                    }
                   if(i==n-1){
                        if(s.charAt(i)-j!='a'+j&&sb.charAt(i-1)!='a'+j){
                            sb.append((char)('a'+j));
                            break;
                        }
                    }
                    if(i>0&&i<n-1&&sb.charAt(i-1)!='a'+j&&s.charAt(i+1)!='a'+j){
                        sb.append((char)('a'+j));
                        break;
                    }
                }
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        }
        else{
            if(s.charAt(0)=='?')return "a";
            else return s;
        }
        
        return sb.toString();
    }
}