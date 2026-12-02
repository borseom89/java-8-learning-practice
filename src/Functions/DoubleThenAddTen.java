package Functions;

import java.util.function.Function;

public class DoubleThenAddTen {
    Function<Integer,Integer> function = x -> x*2;
    Function<Integer,Integer> function1 = x -> x + 10;

    void main() {
        Function<Integer,Integer> function2 = function.andThen(function1);
        System.out.println(function2.apply(3));
    }

}
