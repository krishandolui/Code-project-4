public class Uppercase{
    public static void main ( String [] args ){
        String name = "Krishan";

        int value = name.length();
        // int value = name.length();
        // System.out.println(value);

        // String lstring = name.toLowerCase();
        // System.out.println(lstring);
         
        // String uString = name.toUpperCase();
        // System.out.println(uString);

        // String nontrimString = "               krishan             ";
        // System.out.println(nontrimString);

        // String trimString = "       krishan         ";
        // System.out.println(trimString);

        // System.out.println(name.substring(0));
        // System.out.println(name.substring(1 , 5));

    // System.out.println(name.charAt(1));

    String ModifiedName = "Harry";
    // System.out.println(ModifiedName.indexOf("rry" , 4));
    System.out.println(ModifiedName.lastIndexOf("rry" , 4));


    System.out.println(name.equals("Krishan"));
    System.out.println(name.equalsIgnoreCase("Harry"));


    System.out.println(" I am a escape sequence from \t double qute ");
    }
}