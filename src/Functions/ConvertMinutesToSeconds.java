package Functions;

import java.util.function.Function;

public class ConvertMinutesToSeconds {
    Function<Integer,Integer> function = x -> x * 60;

    void main() {
        System.out.println(function.apply(4));

    }

}
