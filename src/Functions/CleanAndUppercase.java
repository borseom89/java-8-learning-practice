package Functions;

import java.util.function.Function;

public class CleanAndUppercase {
    static void main(String[] args) {
        Function<String,String> function = x -> x.trim();
        Function<String,String> function1 = x -> x.toUpperCase();

        Function<String,String> stringStringFunction = function.andThen(function1);
        System.out.println(stringStringFunction.apply(" hello world   "));

    }
}
