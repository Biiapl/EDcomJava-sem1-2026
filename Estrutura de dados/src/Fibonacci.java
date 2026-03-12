public class Fibonacci {

    public static int fib(int n){
        if (n ==1 || n==2){
            return 1;
        }
        else {
            return fib(n -1) + fib(n -2);

        }
    }
    static void main(String [] args){
        int x = 6;
        int resp = fib(x);
        System.out.println("Termo: " + resp);
    }
}
