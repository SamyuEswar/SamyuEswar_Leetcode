class Solution {
    public int countSegments(String s) {
        s=s.strip();
        if (s.isEmpty()) return 0;
        String[] c=s.split("\\s+");
        return c.length;
    }
}