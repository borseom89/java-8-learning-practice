package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortName {
    static void main(String[] args) {
        List<String> strings = Arrays.asList("Om","Sahil "," Deepak","Mayuri  ","   Ovi","Sanika   ","    Riya    ");

        List<String> strings1 = strings.stream()
                .map(String::trim)
                .map(String::toUpperCase)
                .filter(x -> x.length() >= 5)
                .collect(Collectors.toList());

        System.out.println(strings1);

    }
}
