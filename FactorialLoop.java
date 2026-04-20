public class FactorialLoop {
    public static long factorialIterative ( int n ){
        if ( n < 0 ){
            throw new IllegalArgumentException ("Factorial is not defined for negative numbers :");
        }
        long result = 1 ;
        for (int i = 0 ; i < n ; i++){
            result = result * i ;
        }
        return result ;
    }
    public static void main(String [] args ){
        int number = 5 ;
        System.out.println("Factorial of " + number + " (Loop): " + factorialIterative(number));
        
    }
}