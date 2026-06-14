package org.xatiux.example.git;

import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        createFamousQuoteWriters().forEach(quote -> System.out.println(quote.sayQuote()));
    }

    public static List<Quote>  createFamousQuoteWriters() {
        return Collections.emptyList();
    }
}