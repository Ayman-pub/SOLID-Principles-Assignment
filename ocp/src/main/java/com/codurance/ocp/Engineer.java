package com.codurance.ocp;

public class Engineer implements IPayAmount {
    private final int salary;

    public Engineer(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public int payAmount() {
        return getSalary();
    }
}