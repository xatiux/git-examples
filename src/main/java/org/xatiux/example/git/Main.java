package org.xatiux.example.git;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        createFamousQuoteWriters().forEach(quote -> System.out.println(quote.sayQuote()));
    }

    public static List<Quote> createFamousQuoteWriters() {
        Writer vargasLlosa = new Writer("Mario Vargas Llosa", "¿En qué momento se había jodido el Perú?", List.of("Conversaciones en Catedral", "La Fiuesta del Chivo"));
        return List.of(vargasLlosa);
    }
}