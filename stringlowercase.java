public class stringlowercase {
    public static void main( String [] args ){
        // String name = "Krishan Dolui";
        // name = name.toLowerCase();
        // System.out.println(name);


        // String text = "To lower case ";
        // text = text.replace(" "  , " ");
        // System.out.println(text);

        // // problem

        // String letter = "Dear <|name|>  ,thanks a lot ";

        //  letter = letter.replace("<|name|>" , "Krishan");
        // System.out.println(letter);

        String myString = "This string contains   double and     triple space ";
        System.out.println(myString.indexOf("  "));
        System.out.println(myString.indexOf("    "));
     

        //problem 5 

        String myLetter = "Dear harry  , \n\tthis java is nice !\n\t Thanks |. ";

        System.out.println(myLetter);
    }
}
