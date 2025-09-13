public class string_methods {

    public static void main(String[] args) {
        String name= "geeky";
        System.out.println(name);

        // String length
        System.out.println(name.length());

        // to lowerCase  and UpperCase()
        System.out.println(name.toUpperCase());

        // to trim  => remove space from starting and ending
        String nonTrimmerString = "         platinum          ";
        System.out.println(nonTrimmerString.trim());

        // Sub String from given indexing
        System.out.println(name.substring(3));
        System.out.println(nonTrimmerString.substring(5,18));


        // replacing char
        System.out.println(nonTrimmerString.replace(' ','*'));

        // Start with  and end with
        System.out.println(name.startsWith("g"));

        // chat at
        System.out.println(nonTrimmerString.charAt(12));

        System.out.println(nonTrimmerString.indexOf("p555"));

        // last index
        System.out.println(name.lastIndexOf('e',4));

        // checking equal
        System.out.println(name.equals("geeky"));

    }

}
