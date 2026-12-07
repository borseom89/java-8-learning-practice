package Streams;

import java.util.Arrays;
import java.util.List;

public class EmployeObject {
    static void main(String[] args) {
        Employer employer1 = new Employer(1,"Omborse","AI",155000);
        Employer employer2 = new Employer(2,"Ovi Waghchaure","AI",130000);
        Employer employer3 = new Employer(3,"Suraj Karad","DOC",120000);
        Employer employer4 = new Employer(4,"Riya Raut","AI",12000);

        List<Employer> employers = Arrays.asList(employer1,employer2,employer3,employer4);

        long sumALL = employers.stream().filter(x -> "AI".equals(x.getDepa()))
                .mapToLong(Employer::getSalary).sum();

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

