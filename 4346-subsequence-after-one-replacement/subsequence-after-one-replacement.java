class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if( s.length() > t.length()) return false;
        if(t.contains(s)) return true;
        int l1=0, l2=0, l3=0;
        while(l2<s.length() && l3<t.length()){
            if(s.charAt(l2)==t.charAt(l3)){
                l2++;
            }
            l2=Math.max(l2,l1+1);
            if(s.charAt(l1)==t.charAt(l3)){
                l1++;
            }
            l3++;
        }
        return l2==s.length();
    }
}