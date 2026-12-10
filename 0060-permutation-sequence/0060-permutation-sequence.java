import java.util.ArrayList;
import java.util.List;

class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> numbers = new ArrayList<>();
        int[] fact = new int[n + 1];
        fact[0] = 1;

        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i;
            numbers.add(i);
        }

        k--;
        StringBuilder result = new StringBuilder();

        for (int i = n; i >= 1; i--) {
            int groupSize = fact[i - 1];
            int index = k / groupSize;
            result.append(numbers.remove(index));
            k %= groupSize;
        }

        return result.toString();
    }
}
