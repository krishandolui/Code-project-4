public class digitnum {
    public static int countDigits( int n ){
        if ( n == 0){
            return 1 ;
        }

        int number = Math.abs(n);
        int count = 0;

        while ( number > 0){
            number /= 10 ;
            count++;
        }
        return count ;
    }
    public static void main( String [] args ){
        int number = 987654 ;

        System.out.println("Number of digits in" + number + " is : " + countDigits(number));
    }
    
}
