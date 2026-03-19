import java.util.List;

class Functions {

    static long factorial(long n) {
        return n == 0 ? 1 : n * factorial(n - 1);
    }

    static long fibonacci(long n) {
        return n < 2 ? n : fibonacci(n - 1) + fibonacci(n - 2);
    }

    static long itFib(long n) {
        long x = -1, y = 1;
        for (long i = 0; i < n; i++) {
            long temp = y;
            y = x + y;
            x = temp;
        }
        return x + y;
    }

    static long change(int amount, java.util.List<Integer> coins) {
        if (coins.size() == 0) return 0;    
        if (coins.size() == 1) 
            return amount % coins.get(0) == 0 ? 1 : 0;
        int n = 0;
        var rest = coins.subList(1, coins.size());
        for (; amount > 0; amount -= coins.get(0))
            n += change(amount, rest);
        return (amount == 0 ? 1 : 0) + n;
    }

    static long itChange(int amount, java.util.List<Integer> coins) {
        int n = 0;
        
        return n;
    }

    static void main() {
        IO.println(itChange(100, List.of(1, 5, 10, 25, 50)));
    }

}