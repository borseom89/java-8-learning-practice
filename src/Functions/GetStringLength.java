package Functions;

import java.util.function.Function;

public class GetStringLength {
    static void main(String[] args) {
        Function<String,Integer> function = x -> x.length();
        System.out.println(function.apply("hello"));
    }
}
