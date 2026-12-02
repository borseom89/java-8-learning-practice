package Functions;

import java.util.function.Function;

public class toUpperCase {
    static void main(String[] args) {
        Function<String,String> function = x -> x.toUpperCase();
        System.out.println(function.apply("hello om"));
    }
}
