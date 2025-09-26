package com.solidprinciple.afterlsp;

public class Penguin extends Bird implements Walkable {
    @Override
    public void eat() {
        System.out.println("Penguin is having food..");
    }

    @Override
    public void walk() {
        System.out.println("Penguin is going to nani's home..");
    }
}
