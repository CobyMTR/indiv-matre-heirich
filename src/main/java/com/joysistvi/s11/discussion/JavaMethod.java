package com.joysistvi.s11.discussion;

public class JavaMethod {

    // syntax

    /*
           returnType methodName(parameters){
           // method body
     */

    public static void main(String[] args) {
        // Method invocation only requires method signature
        greet("Coby");
        sum(50, 100, 150);
    }

    // Method greet will only displays something, it gives nothing back
    static void greet(String name) {
        print(name);

        System.out.println("Hello, " + name);
    }

    static void print(String wordToPrint) {
        System.out.println(wordToPrint);
    }

    static int sum(int a, int b, int c) {
        return a + b + c;

    }
}
