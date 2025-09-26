package com.solidprinciple.beforelsp;

public class Penguin implements BirdBeforeLSP{
    @Override
    public void fly() {
        throw new IllegalArgumentException("Penguin Can't fly..");
    }

    @Override
    public void eat() {
        System.out.println("Bird having its food..");
    }
}
