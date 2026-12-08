class Solution {
    public boolean isAnagram(String s, String t) {
        char[] ch = s.toCharArray();
        Arrays.sort(ch);
        String s1 = new String(ch);
        ch = t.toCharArray();
        Arrays.sort(ch);
        String t1 = new String(ch);

        if(s1.equals(t1)) {
            return true;
        }

        return false;
    }
}
