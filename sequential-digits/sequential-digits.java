class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        String digits = "123456789";
        List<Integer> result = new ArrayList<>();
        int ll = String.valueOf(low).length();
        int hl = Math.min(9, String.valueOf(high).length());
        for (int len = ll; len <= hl; len++) {
            for (int i = 0; i <= 9 - len; i++) {
                int num = Integer.parseInt(digits.substring(i, i + len));
                if (num >= low && num <= high) {
                    result.add(num);
                } else if (num > high) {
                    break;
                }
            }
        }
        return result;
    }
}