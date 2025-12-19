package org.example;

public class Main {
    public static void main(String[] args) {
        DnaSequenceCounter counter = new DnaSequenceCounter();

        var result = counter.count("ATCGGCTAAGCTAGGCTA");

        System.out.println(result);

    }
}