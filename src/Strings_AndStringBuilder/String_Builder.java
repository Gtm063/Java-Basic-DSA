package Strings_AndStringBuilder;

public class String_Builder {
    public static void main(String[] args) {
        StringBuilder builder=new StringBuilder();
        for (int i = 0; i < 26; i++) {
            char ch=(char)('a'+i);
            builder.append(ch);
            //in this case it is not creating new object
            //it is just changing the existing object
        }
        System.out.println(builder);

        builder.deleteCharAt(0);
        //delete the first character

        builder.reverse();
        System.out.println(builder);
        //will reverse it
    }

}
