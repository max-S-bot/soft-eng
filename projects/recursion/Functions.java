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

    static long change(int amount, List<Integer> coins) {
        if (coins.size() == 0) return 0;    
        if (coins.size() == 1) 
            return amount % coins.get(0) == 0 ? 1 : 0;
        long n = 0;
        var rest = coins.subList(1, coins.size());
        for (; amount > 0; amount -= coins.get(0))
            n += change(amount, rest);
        return (amount == 0 ? 1 : 0) + n;
    }

    static record Foo(int amount, List<Integer> coins) {}

    static long memChange(int amount, List<Integer> coins) {
        var map = new java.util.HashMap<Foo, Long>();
        var baz = memChange(amount, coins, map);
        IO.println(map);
        return baz;
    }

    static long memChange(int amount, List<Integer> coins, java.util.Map<Foo, Long> cache) {
        var foo = new Foo(amount, coins);
        if (cache.containsKey(foo))
            return cache.get(foo);
        if (coins.size() == 0) return 0;    
        if (coins.size() == 1) 
            return amount % coins.get(0) == 0 ? 1 : 0;
        long n = 0;
        var rest = coins.subList(1, coins.size());
        for (; amount > 0; amount -= coins.get(0))
            n += memChange(amount, rest, cache);
        cache.put(foo, (amount == 0 ? 1 : 0) + n);
        return (amount == 0 ? 1 : 0) + n;
    }

    static long arrMemChange(int amount, List<Integer> coins) {
        var cache = new long[coins.size()][amount];
        for (var r : cache) java.util.Arrays.fill(r, -1);
        return arrMemChange(amount, coins, cache);
    }

    static long arrMemChange(int amount, List<Integer> coins, long[][] cache) {
        if (coins.size() == 0) return 0;  
        if (cache[cache.length - coins.size()][amount - 1] != -1)
            return cache[cache.length - coins.size()][amount  - 1];  
        if (coins.size() == 1) 
            return amount % coins.get(0) == 0 ? 1 : 0;
        var og = amount;
        long n = 0;
        var rest = coins.subList(1, coins.size());
        for (; amount > 0; amount -= coins.get(0))
            n += arrMemChange(amount, rest, cache);
        cache[cache.length - coins.size()][og - 1] = (amount == 0 ? 1 : 0) + n;
        return (amount == 0 ? 1 : 0) + n;
    }

    static long itArrMemChange(int amount, List<Integer> coins) {
        var cache = new long[coins.size()][amount];
        var amounts =  new java.util.ArrayList<Integer>();
        for (var r : cache) java.util.Arrays.fill(r, -1);
        for (int i = 0; i < coins.size(); i++) {
            for (int a = amount; a >= 0; a -= coins.get(i)) {
                amounts.add(a);
            }
            for (var foo : amounts)
                ;
        }
        return 0;
    }

    static long itChange(int amount, List<Integer> coins) {
        int n = 0;
        List<Integer> foo = new java.util.ArrayList<>();
        /*for (int i = 0; ;) {
            for (int a = 0; a <= amount; a += coins.get(i))
                ;
        }*/

        return n;
    }

    static void main() {
       /* treeToList(new Node() {{
            left = new Node() {{
                left = new Node() {{
                    val = 1;
                }};
                right = new Node() {{
                    val = 3;
                }};
                val = 2;
            }};
            right = new Node() {{
                val = 5;
            }};
            val = 4;
        }}); */
        IO.println(memChange(100, List.of(1,5, 10, 25, 50)));
    }

    static void treeToList(Node n) {
        if (n == null) return;
        treeToList(n.left);
        IO.println(n.val);
        treeToList(n.right);
    }

}

class Node {
    Node left;
    Node right;
    int val;
}
