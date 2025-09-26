package com.solidprinciple.afterisp;

public class MultiFuncPrinter extends Printer implements Scanner{
    @Override
    public void print() {
        System.out.println("Printing..");
    }

    @Override
    public void scan() {
        System.out.println("Scanning..");
    }
}
