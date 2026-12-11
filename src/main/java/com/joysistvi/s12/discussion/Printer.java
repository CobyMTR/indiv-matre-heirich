package com.joysistvi.s12.discussion;

import static com.joysistvi.s12.discussion.VariableScope.b;

public class Printer {

    public static void main(String[] args) {
        VariableScope.b();
        VariableScope obj = new VariableScope();
        obj.a();
    }

}
/*
   static property belongs to the class
   instance belongs property to the instance
 */