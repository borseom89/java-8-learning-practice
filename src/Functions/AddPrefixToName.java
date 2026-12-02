package Functions;

import java.util.function.Function;

public class AddPrefixToName {
    static void main(String[] args) {
        Function<String,String> function = x -> "Mr. "+x;
        System.out.println(function.apply("Rahul"));
    }
}
