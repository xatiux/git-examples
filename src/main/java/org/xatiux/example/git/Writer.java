package org.xatiux.example.git;

import java.util.List;

public class Writer implements Quote{
    protected final String name;
    protected final String famousQuote;
    protected final List<String> books;

    public Writer (String name, String famousQuote, List<String> books){
        this.name = name;
        this.famousQuote = famousQuote;
        this.books = books;
    }
    @Override
    public String sayQuote() {
        return famousQuote;
    }
}
