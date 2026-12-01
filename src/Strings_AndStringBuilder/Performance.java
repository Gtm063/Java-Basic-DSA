package Strings_AndStringBuilder;

public class Performance {
    public static void main(String[] args) {
        String series="";
        for (int i = 0; i < 26; i++) {
            char ch=(char)('a'+i);
            series+=ch;
        }
        System.out.println(series);
        //it has poor performance as there is wastage of memory
        //everytime it is creating a new object copying previous value+new
        //so that there is another concept i.e "StringBuilder"
    }
}
