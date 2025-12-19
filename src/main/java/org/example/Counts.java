package org.example;

public class Counts {
    private int adenineCount;
    private int cytosineCount;
    private int guanineCount;
    private int thymineCount;

    public int getAdenineCount() {
        return adenineCount;
    }

    public int getCytosineCount() {
        return cytosineCount;
    }

    public int getGuanineCount() {
        return guanineCount;
    }

    public int getThymineCount() {
        return thymineCount;
    }

    public void incrementAdenineCount() {
        this.adenineCount++;
    }

    public void incrementCytosineCount() {
        this.cytosineCount++;
    }

    public void incrementGuanineCount() {
        this.guanineCount++;
    }

    public void incrementThymineCount() {
        this.thymineCount++;
    }

    @Override
    public String toString() {
        return "Counts{" +
                "adenineCount=" + adenineCount +
                ", cytosineCount=" + cytosineCount +
                ", guanineCount=" + guanineCount +
                ", thymineCount=" + thymineCount +
                '}';
    }
}
