package de.factorizer;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

//import de.factorizer.Factorizer;
import org.junit.jupiter.api.Order;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.hamcrest.Matchers;
//import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.MatcherAssert.assertThat;

public class FactorizerTests {

    /**
     * Object under test: reference to singleton instance of (hidden) implementation
     * class.
     */
    private final Factorizer factorizer = Factorizer.getInstance();

    private List<Integer> expected, actual;
    private long n;

    @Test
    @Order(100)
    void test100_factorize_case_n_is_0() {
        n = 0L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty()); // factorize(0) -> empty list
    }

    @Test
    @Order(101)
    void test101_factorize_case_n_is_1() {
        n = 1L;
        // factorize(1) -> empty list
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());
    }

    @Test
    @Order(102)
    void test102_factorize_case_n_is_2() {
        n = 2L;
        expected = List.of(2);
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual); // factorize(2) -> [2]
    }

    @Test
    @Order(103)
    void test103_factorize_case_n_is_3() {
        n = 3L;
        // factorize(3) -> [3]

        expected = List.of(3);
        actual = factorizer.factorize(n);

        assertIterableEquals(expected, actual);
    }

    @Test
    @Order(112)
    void test112_factorize_case_n_is_12() {
        n = 12L;
        expected = List.of(3, 2, 2); // mind order, could also be [2, 3, 2]
        // expected.sort(Long::compare);
        actual = factorizer.factorize(n);
        // actual.sort(Long::compare);
        // assertIterableEquals(expected, actual); // iterable vergleicht die zahlen in
        // der reihenfolge
        // junit hat keine Tests die Reihnfolge tolerieren

        // use Hamcrest matcher to compare two lists ignoring order
        assertThat(expected, Matchers.containsInAnyOrder(actual.toArray()));

        // Frage warum klappt nicht ohne dependencies?

    }

    /**
     * Test other regular cases: n=1, n=2, n=3, n=4, n=27, n=65536, n=10952347,
     * n=100000039 (prime number).
     */
    @Test
    @Order(200)
    void test200_factorize_other_regular_cases() {
        Stream.of(1, 2, 3, 4, 27, 65536, 10952347, 100000039)
                // .mapToLong(Integer::longValue)
                .forEach(n -> {
                    actual = factorizer.factorize(n.longValue());
                    switch (n) {
                        case 1:
                            expected = List.of();
                            break;
                        case 2:
                            expected = List.of(2);
                            break;
                        case 3:
                            expected = List.of(3);
                            break;
                        case 4:
                            expected = List.of(2, 2);
                            break;
                        case 27:
                            expected = List.of(3, 3, 3);
                            break;
                        case 65536:
                            expected = List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2);
                            break;
                        case 10952347:
                            expected = List.of(7, 23, 59, 1153);
                            break;
                        case 100000039:
                            expected = List.of(100000039);
                            break;
                    }
                    assertThat(expected, Matchers.containsInAnyOrder(actual.toArray()));
                });
    }

    /**
     * Test valid corner cases: n=0, n=2147483646 (MAX_INT-1), n=2147483647
     * (MAX_INT).
     */
    @Test
    @Order(300)
    void test300_factorize_corner_cases() {
        Stream.of(0, 2147483646, 2147483647)
                // .mapToLong(Integer::longValue)
                .forEach(n -> {
                    actual = factorizer.factorize(n.longValue());
                    switch (n) {
                        case 0:
                            expected = List.of();
                            break;
                        case 2147483646:
                            expected = List.of(2, 3, 3, 7, 11, 31, 151, 331);
                            break;
                        case 2147483647:
                            expected = List.of(2147483647);
                            break;

                    }
                    assertThat(expected, Matchers.containsInAnyOrder(actual.toArray()));
                });
    }

    /**
     * Test (invalid) exception cases: n=-1, n=-10, n=-2147483648 (-MAX_INT).
     * Exception cases that test that method {@code factorize(int n)} throws
     * {@code IllegalArgumentException} with message: "illegal negative parameter:
     * n".
     */
    @Test
    @Order(400)
    void test400_factorize_exception_cases() {
        Stream.of(-1, -10, -2147483648)
                // .mapToLong(Integer::longValue)
                .forEach(n -> {
                    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                            () -> factorizer.factorize(n.longValue()));
                    assertEquals(String.format("illegal negative parameter: %d", n), exception.getMessage());
                });

    }
}
