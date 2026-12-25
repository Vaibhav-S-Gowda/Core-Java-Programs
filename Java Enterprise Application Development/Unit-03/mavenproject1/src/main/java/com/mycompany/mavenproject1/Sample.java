package com.mycompany.mavenproject1;

class Test {
    static{
        System.out.println("Hello Static!!");
    }
    public static void main(String...args) {
        try {
            Class.forName("Hello");
        }
        catch (ClassNotFoundException e) {
            System.out.println("Invalid Class");
        }
    }
}