public class largestThreenumber {
    public static int findLargest ( int a , int b , int c ){
        if ( a >= b && a >= c ){
            return a ;
        } else if ( b >= a && b >= c ){
            return b ;
        }
        else {
            return c ;
        }
    }
        public static void main( String [] args ){
            System.out.println("largets of ( 5 , 12 , 9): " + findLargest( 5 , 12 , 9   ));
        } 
    
    
}
