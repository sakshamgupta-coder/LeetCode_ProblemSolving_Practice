class Solution {
    public String convertToTitle(int n) {
        String s = "";
        if (n == 0) return s;
        if (n % 26 == 0) s += 'Z';
        else s += (char) (n % 26 + 'A' - 1);
        return convertToTitle((n - 1) / 26) + s;
    }
}