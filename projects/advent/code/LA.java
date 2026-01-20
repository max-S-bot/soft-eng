import java.util.*;

public class LA {
    // will find integer solutions for 
    // an equation of the form 
    // sigma(coefficients[i]*x[i]) = sum
    // and return them as an array of every 
    // possible x 
    public static List<Integer> solveEq(int[] coefficients, int sum, Machine m) {
        assert Arrays.stream(coefficients).min().getAsInt() > 0;
        return legwork(coefficients, sum, m, new int[m.joltage().length], 0, 0);
    }


    private static List<Integer> legwork(int[] coefficients, int sum, Machine m, int[] soFar, int curVal, int curIdx) {
        if (coefficients.length == 1) {
            if (sum%coefficients[0] != 0)
                return List.of();
            int x = sum / coefficients[0];
            IO.println(Arrays.toString(soFar));
            for (int i=0; i<x; i++) 
                Day10.click(soFar, m.buttons()[curIdx]);
            if (Arrays.equals(m.joltage(), soFar)) {
                return List.of(curVal + x);
            } else {
                IO.println(Arrays.toString(soFar));
                return List.of();
            }
        }
        int g = gcd(coefficients);
        if (sum % g != 0) return List.of();
        sum /= g;
        Arrays.setAll(coefficients, c -> coefficients[c]/g);
        var solutions = new ArrayList<Integer>();
        for (int x=0; x<=sum/coefficients[0]; x++) {
            solutions.addAll(legwork(Arrays.copyOfRange(coefficients, 1, coefficients.length), sum, m, Arrays.copyOf(soFar, soFar.length), curVal+x, curIdx+1));
            sum -= coefficients[0];
            Day10.click(soFar, m.buttons()[curIdx]);
            if (Day10.tooFat(soFar, m.joltage())) break;
        }
        return solutions;
    }

    public static int gcd(int... nums) {
        out: for (int i=Arrays.stream(nums).min().getAsInt(); ; i--) {
            for (int n : nums)
                if (n%i != 0)
                    continue out;
            return i;
        }
    }
}
