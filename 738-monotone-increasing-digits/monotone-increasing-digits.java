class Solution {
    public int monotoneIncreasingDigits(int n) {
        int temp=n;
        char[] a= String.valueOf(n).toCharArray();
        int r = a.length-1;
        for(int i=a.length-1; i>0; i--){
            if(a[i]<a[i-1]){
                r=i-1;
                a[i-1]--;
            }
        }
        for(int i=r+1; i<a.length; i++){
            a[i]='9';
        }
        return Integer.parseInt(new String(a));
    }
}