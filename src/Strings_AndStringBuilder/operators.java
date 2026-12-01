package Strings_AndStringBuilder;

import java.util.ArrayList;

public class operators {
    public static void main(String[] args) {
        System.out.println('a'+'b');
        //changes to its ascii value then add it

        System.out.println("a"+"b");

        System.out.println('a'+3);
        //ascii value of a +3=97+3

        System.out.println((char)('a'+3));
        //converts ascii value to character

        System.out.println("a"+1);
        //this is same as after a few steps: "a" +"1"
        //integer will be converted to Integer that will call toString()

        System.out.println("pujan"+ new ArrayList<>());
        System.out.println("pujan"+ new Integer(63));

        //!! "+" operator only defined to primitive or any one of the value is string
        System.out.println(new Integer(56)+""+new ArrayList<>());
        //here,"+" only works as there is an empty string!
    }
}
