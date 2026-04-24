package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

class FactorizerImpl implements Factorizer {

    private static Factorizer instance = null;

    private FactorizerImpl() {
    }

    static Factorizer getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    @Override
    public void run(String[] args) {
        Stream.of(args)
                .map(arg -> writtenNumbers(arg))
                .map(arg -> {
                    try {
                        return Optional.of(Long.parseLong(arg));
                    } catch (NumberFormatException e) {
                        System.out.println("Not a number");
                        Optional<Long> empty = Optional.empty();
                        return empty;
                    }
                })
                .forEach(arg -> {
                    arg.ifPresentOrElse(v -> {
                        var list = factorize(v);
                        String isPrime = list.size() == 1 ? "(isPrime)" : "";
                        System.out.println(String.format(" - n=%s -> %s%s", v, list, isPrime));
                    }, () -> {
                        // System.out.println(String.format("Is not a number"));
                    });

                });
    }

    @Override
    public List<Integer> factorize(Long n) {

        if(n < 0) throw new IllegalArgumentException(String.format("illegal negative parameter: %d", n));

        List<Integer> result = new ArrayList<>();

        if (n == 0L || n == 1)
            return List.of();

        while (n % 2 == 0) {
            n /= 2;
            result.add(2);
        }
        int p = 3;
        while ((long) p * p <= n) {
            while (n % p == 0) {
                result.add(p);
                n /= p;
            }
            p += 2;
        }

        if (n > 1)
            result.add(n.intValue());

        return result;

    }

    // fill in remaining code
    private String writtenNumbers(String n) {
        final Map<String, String> numbers = Map.of(
                "null", "0", "eins", "1", "zwei", "2", "drei", "3", "sechs", "6", "sieben", "7", "acht", "8", "neuen",
                "9", "zehn", "10");

        return Optional.ofNullable(numbers.get(n)).orElse(n);
    }

}