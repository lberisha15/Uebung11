package h2;

public class H2_main {
    private static long[] cache;
    public static void main(String[] args){

    }
    public static void benchmark(int n) {
        long start;
        long end;
        long result;

        start = System.nanoTime();
        result = fibonacci(n);
        end = System.nanoTime();
        System.out.println("fibonacci:" + result + ",  " + "Elapsed nanoseconds:" +  (end-start));

        cache = new long[n+1];
        start = System.nanoTime();
        result = fibonacciCached(n);
        end = System.nanoTime();
        System.out.println("fibonacciCached:" + result + ",  " + "Elapsed nanoseconds:" +  (end-start));


        start = System.nanoTime();
        result = fibonacciIter(n);
        end = System.nanoTime();
        System.out.println("fibonacciIter:" + result + ",  " + "Elapsed nanoseconds:" +  (end-start));



    }
    public static long fibonacci(int n){
        if(n==1 || n==2){
            return 1;
        }
        return fibonacci(n-1) + fibonacci(n-2);

    }
    public static long fibonacciCached(int n){
        if(n==1 || n==2){
            return 1;
        }
        if(cache[n] != 0){
            return cache[n];
        }
        cache[n] = fibonacciCached(n-1) + fibonacciCached(n-2);
        return cache[n];

    }
    public static long fibonacciIter(int n){
        if(n==1 || n==2){
            return 1;
        }
        long prev1 = 1;
        long prev2 = 1;
        long i=n;
        long sol = 0;
        while(i>=3){
            sol = prev1 + prev2;
            prev2 = prev1;
            prev1 = sol;
            i--;
        }
        return sol;

    }

}
