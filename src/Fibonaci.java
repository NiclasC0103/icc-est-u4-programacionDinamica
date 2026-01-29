import java.util.HashMap;
import java.util.Map;

public class Fibonaci {
    
    //Complejidad: O(2^n) - EXPONENCIAL
    public long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    Map<Integer, Long> memo = new HashMap<>();

    //Complejidad: O(n), Espacio: O(n)
    public long fibonacciTD(int n){
        if(n <= 1)
            return n;
        if(memo.containsKey(n))
            return memo.get(n);

        long result = fibonacciTD(n-1) + fibonacciTD(n-2);
        memo.put(n, result);
        return result;
    }

    //Complejidad: O(n), Espacio: O(n) //Tabulacion
    public long fibonacciBU(int n){
        if(n <= 1)
            return n;
        long[] dp = new long[n+1];
        dp[0] = 0;
        dp[1] = 1;
        for(int i = 2; i <= n; i++){
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    // Complejidad: O(n), Espacio: O(1) - Optimo
    public long fibOptimizado(int n){
        if(n <= 1)
            return n;
        
        long a = 0;
        long b = 1;
        long c;

        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        
        return b;
    }
}
