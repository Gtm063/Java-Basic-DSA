package Strings_AndStringBuilder;

import java.util.Arrays;

public class Methods {
    public static void main(String[] args) {
        String name="PuJan Gautam";
        System.out.println(Arrays.toString(name.toCharArray()));
        //will create character array

        System.out.println(name.toLowerCase());
        //changes to lowercase without changing original

        System.out.println(name);
        //it is not changed->as string is immutable

        System.out.println(Arrays.toString(name.split(" ")));
        //will split into array if it consists a space
    }
}
