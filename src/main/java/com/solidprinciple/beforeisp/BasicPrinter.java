package com.solidprinciple.beforeisp;

public class BasicPrinter implements MultiFuncDevice{
    @Override
    public void print() {
        System.out.println("Printing..");
    }

    @Override
    public void scan() {
    //No work
    }

    @Override
    public void fax() {
    //NO work
    }
}
