class Solution {
    public boolean checkPerfectNumber(int num) {
        ArrayList<Integer> list = new ArrayList<>();
        int sum = 1;

        if (num == 1) {
            return false;
        }

        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) {
                sum = sum + i;

                if (num / i != i) {
                    sum = sum + num / i;
                }
            }
        }
        return sum == num;

    }
}