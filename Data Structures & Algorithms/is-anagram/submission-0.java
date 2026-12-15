class Solution {
    public boolean isAnagram(String s, String t) {
        char[] c=s.toCharArray();
        char[] h=t.toCharArray();
        Arrays.sort(c);
        Arrays.sort(h);
        if(Arrays.equals(c,h))
        {
            return true;
        }
        else{
        return false;
        }
    }
}
