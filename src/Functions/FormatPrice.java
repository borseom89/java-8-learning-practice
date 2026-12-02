package Functions;

import java.util.function.Function;

public class FormatPrice {
    static void main(String[] args) {
        Function<Integer,String> function = x -> "Price: $"+x;

        System.out.println(function.apply(250));
    }
}
