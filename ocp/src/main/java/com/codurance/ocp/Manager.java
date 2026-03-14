package com.codurance.ocp;

public class Manager implements IPayAmount {
    private final int salary;
    private final int bonus;

    public Manager(int salary, int bonus) {
        this.salary = salary;
        this.bonus = bonus;
    }

    public int getSalary() {
        return salary;
    }

    public int getBonus() {
        return bonus;
    }

    @Override
    public int payAmount() {
        return getSalary() + getBonus();
    }
}