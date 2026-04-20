public class Num {
    public static int number ( int n ){
        int reversed = 0 ;
        int original = n ;

        while ( original != 0 ){
            int digit = original % 10 ;

            reversed = reversed * 10 + digit ;

            original /= 10 ;
        }
        return reversed ;
    }

    public static void main( String [] args ){
        int number = 123456;
        System.out.println("Original:" + number);
        System.out.println("Reversed:"+ number(number));
    }
    
}
