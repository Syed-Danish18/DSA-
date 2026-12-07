class Solution {
    public int minimumBuckets(String s) {
        int count = 0;
        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 'H') {

                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                if (i + 1 < arr.length && arr[i + 1] == '.') {
                    count++;
                    arr[i + 1] = 'B';
                }
                else if (i > 0 && arr[i - 1] == '.') {
                    count++;
                    arr[i - 1] = 'B';
                }
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}