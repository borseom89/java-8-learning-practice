package Functions;

import java.util.function.Function;

public class GetFirstCharacter {
    static void main(String[] args) {
        Function<String,Character> function = x -> x.charAt(0);

        System.out.println(function.apply("Hello"));
    }
}
