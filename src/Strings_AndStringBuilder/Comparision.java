package Strings_AndStringBuilder;

public class Comparision {
    public static void main(String[] args) {
        String a="pujan";
        String b="pujan";
        System.out.println(a==b);
        //gives true cause a and b are pointing to same object!

        String name1=new String("pujan");
        String name2=new String("pujan");
        System.out.println(name1==name2);
        //gives false because it is creating different object

        //if you want to check whether the value are same or not, you have to use ".equals"!
        System.out.println(name1.equals(name2));
    }
}
