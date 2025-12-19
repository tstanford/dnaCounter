package org.example;

public class DnaSequenceCounter {
    public Counts count(String dna) {
        Counts counts= new Counts();
        for(char c : dna.toCharArray()) {
            switch(c) {
                case 'A' -> counts.incrementAdenineCount();
                case 'C' -> counts.incrementCytosineCount();
                case 'G' -> counts.incrementGuanineCount();
                case 'T' -> counts.incrementThymineCount();
            }
        }

        return counts;
    }
}
