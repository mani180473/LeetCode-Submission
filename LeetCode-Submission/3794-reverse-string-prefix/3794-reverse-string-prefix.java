class Solution {
    public String reversePrefix(String s, int k) {
        int l = 0, h = k-1;
        char S[] = s.toCharArray();
        while(l<h){
            char temp = S[l];
            S[l] = S[h];
            S[h] = temp;
            l++;
            h--;
        }
        return new String(S);
    }
}