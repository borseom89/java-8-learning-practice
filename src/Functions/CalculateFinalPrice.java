package Functions;

import java.util.function.Function;

public class CalculateFinalPrice {
    static void main(String[] args) {
        Function<Integer,Float> function = x -> x * 0.18f + x;
        System.out.println(function.apply(250));
    }
}
