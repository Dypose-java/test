package tests.test;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Integer i=200;
        Integer i2=200;
        System.out.println(i==i2);
        System.out.println(i.intValue()==i2.intValue());
        byte b = i.byteValue();
        System.out.println(b);
        boolean equals = i.equals(i2);
        System.out.println(equals);

    }
}