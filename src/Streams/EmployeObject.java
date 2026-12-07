package Streams;

import java.util.Arrays;
import java.util.List;

public class EmployeObject {
    static void main(String[] args) {
        Employer1 employer1 = new Employer1(1,"Omborse","AI",155000);
        Employer1 employer2 = new Employer1(2,"Ovi Waghchaure","AI",130000);
        Employer1 employer3 = new Employer1(3,"Suraj Karad","DOC",120000);
        Employer1 employer4 = new Employer1(4,"Riya Raut","AI",12000);

        List<Employer1> employers = Arrays.asList(employer1,employer2,employer3,employer4);

        long sumALL = employers.stream().filter(x -> "AI".equals(x.getDepa()))
                .mapToLong(Employer1::getSalary).sum();

        boolean isTrue = employers.stream().anyMatch(x -> x.getSalary() >= 150000);


        System.out.println(sumALL);
        System.out.println(isTrue);
    }
}

class Employer1 {
    private int id;
    private String name;
    private String depa;
    private long salary;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepa() {
        return depa;
    }

    public long getSalary() {
        return salary;
    }

    public Employer1(int id, String name, String depa, long salary) {
        this.id = id;
        this.name = name;
        this.depa = depa;
        this.salary = salary;
    }
}

