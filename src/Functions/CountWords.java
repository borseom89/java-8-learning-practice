package Functions;

import java.util.function.Function;

public class CountWords {
    static void main(String[] args) {
        Function<String,Integer> function = x -> x.trim().split(" ").length;

        System.out.println(function.apply("  Java is Best    " ));
    }
}
