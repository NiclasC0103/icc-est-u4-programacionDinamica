import java.util.concurrent.Callable;

public class App <T> {
    public static void main(String[] args) throws Exception {
        runFibonaci();
        runFibonaciTD();
        runFibonaciBU();
        runFibOptimizado();
    }

    private static void runFibonaci() throws Exception{
        Fibonaci fibonaci = new Fibonaci();
        int n = 47;
        long result = medirTiempo(() -> fibonaci.fibonacci(n));
        System.out.println("Fibonacci of " + n + " is: " + result);
    }

    private static void runFibonaciTD() throws Exception{
        Fibonaci fibonaci = new Fibonaci();
        int n = 47;
        long resultTD = medirTiempo(() -> fibonaci.fibonacciTD(n)); 
        System.out.println("FibonacciTD of " + n + " is: " + resultTD);
    }

    private static void runFibonaciBU() throws Exception{
        Fibonaci fibonaci = new Fibonaci();
        int n = 47;
        long resultBU = medirTiempo(() -> fibonaci.fibonacciBU(n)); 
        System.out.println("FibonacciBU of " + n + " is: " + resultBU);
    }

    private static void runFibOptimizado() throws Exception{
        Fibonaci fibonaci = new Fibonaci();
        int n = 47;
        long resultOpt = medirTiempo(() -> fibonaci.fibOptimizado(n)); 
        System.out.println("FibonacciOpt of " + n + " is: " + resultOpt);
    }

    public static <T> T medirTiempo(Callable<T> funcion) throws Exception{
        long startTime = System.nanoTime();

        T resultado = funcion.call();

        long endTime = System.nanoTime();
        long duration = endTime - startTime;

        double seconds = (double) duration / 1_000_000_000.0;

        System.out.println("Tiempo de ejecucion: " + seconds + " nanosegundos");
        return resultado;
    }
}
