public class fib{
    public static void main(String[] args) {
        int n = 5; 
        System.out.println("La posicion " + n + " de la serie es: ");
    
            for (int i = 1; i <= n; i++) {
            System.out.print(fib(i-1) + " ");
        }
}
    public static int fib (int n) {
        if (n <= 1) return n;
        
        return fib(n - 1) + fib(n - 2);
    }
}