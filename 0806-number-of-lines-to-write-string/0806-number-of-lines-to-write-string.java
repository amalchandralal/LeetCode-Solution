class Solution {
    public int[] numberOfLines(int[] widths, String s) {
        int lines = 1;
        int sum = 0;

        for (char ch : s.toCharArray()) {
            int width = widths[ch - 'a'];

            if (sum + width > 100) {
                lines++;
                sum = width;
            } else {
                sum += width;
            }
        }

        return new int[]{lines, sum};
    }
}