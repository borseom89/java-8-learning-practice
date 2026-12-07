package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingEmpoyes {
    static void main(String[] args) {
        Employer1 employer1 = new Employer1(1,"Omborse","AI",155000);
        Employer1 employer2 = new Employer1(2,"Ovi Waghchaure","AI",130000);
        Employer1 employer3 = new Employer1(3,"Suraj Karad","DOC",120000);
        Employer1 employer4 = new Employer1(4,"Riya Raut","AI",12000);

        List<Employer1> employers = Arrays.asList(employer1,employer2,employer3,employer4);

        Map<String,List<Employer1>> map = employers.stream().collect(Collectors.groupingBy(Employer1::getDepa));

        System.out.println(map);
    }
}