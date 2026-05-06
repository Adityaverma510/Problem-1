import java.util.*;

public class CyclicSubstringMaxSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String S = sc.nextLine().trim();
        System.out.println(maxCyclicSubstringSum(S));
        sc.close();
    }

    private static int maxCyclicSubstringSum(String S) {
        int n = S.length();
        String doubled = S + S;
        Set<Character> seen = new HashSet<>();
        int left = 0, currentSum = 0, maxSum = 0;

        for (int right = 0; right < doubled.length(); right++) {
            char c = doubled.charAt(right);
            int val = c - 'a' + 1;

            while (seen.contains(c) || right - left >= n) {
                char leftChar = doubled.charAt(left++);
                currentSum -= (leftChar - 'a' + 1);
                seen.remove(leftChar);
            }

            seen.add(c);
            currentSum += val;
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}
