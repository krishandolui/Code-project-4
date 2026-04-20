public class Oddeven {
    public static String checkEvenOrOdd( int num  ){
        if ( num % 2 == 0 ){
            return "Even";
        }
        else {
            return "odd";
        }
    }

    public static void main( String [] args ){
        System.out.println( "10 is " + checkEvenOrOdd(10));
        System.out.println("17 is " + checkEvenOrOdd(17));
    }

    
}
