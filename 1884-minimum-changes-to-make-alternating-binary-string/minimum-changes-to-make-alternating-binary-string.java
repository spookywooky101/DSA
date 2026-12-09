class Solution {
    public int minOperations(String s) {
        int one =0;
        int two =0;
        int n = s.length();

        for(int i =0;i<n;i++){
            if((i%2==0 && s.charAt(i)!='0') || (i%2!=0 && s.charAt(i)!='1')){
                one++;
            }
             if((i%2==0 && s.charAt(i)!='1') || (i%2!=0 && s.charAt(i)!='0')){
                two++;
            }
        }
        return Math.min(one,two);
    }
}