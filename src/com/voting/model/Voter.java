package com.voting.model;

public class Voter {
    private int id;
    private String name;
    private String candidate;

    public Voter(int id, String name, String candidate) {
        this.id = id;
        this.name = name;
        this.candidate = candidate;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCandidate() { return candidate; }
}

