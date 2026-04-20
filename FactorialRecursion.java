public class FactorialRecursion{
    public static long factorialRecursion(int n ){
        if ( n < 0 ){
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");

        }
        if ( n == 0 || n == 1 ){
            return 1 ;
        }
        else {
            return n * factorialRecursion( n - 1);
        }
    }
    public static void main( String [] args ){
        int number = 5 ;
        System.out.println("Factorial of " + number + " ( Recursive ): " + factorialRecursion(number));
    }
}