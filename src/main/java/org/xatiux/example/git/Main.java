package org.xatiux.example.git;

import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        createFamousQuoteWriters().forEach(quote -> System.out.println(quote.sayQuote()));
    }

    public static List<Quote>  createFamousQuoteWriters() {
        Writer garciaMarquez = new Writer("Gabriel García Marquez", "Uno no se muere cuando debe, sino cuando puede", List.of("Cien años de soledad", "El amor en tiempos de cólera"));
        return List.of(garciaMarquez);
    }
}