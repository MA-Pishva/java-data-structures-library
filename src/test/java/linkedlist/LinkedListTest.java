package linkedlist;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.NoSuchElementException;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    private static Stream<Arguments> list() {
        return Stream.of(
                Arguments.of(new SinglyLinkedList<String>()),
                Arguments.of(new TailedLinkedList<String>()),
                Arguments.of(new DoublyLinkedList<String>()),
                Arguments.of(new CircularDoublyLinkedList<String>())
        );
    }

    @ParameterizedTest
    @MethodSource("list")
    void getFirstFromEmptyList(MyLinkedList<String> l) {
        assertThrows(NoSuchElementException.class, l::getFirst);
    }

    @ParameterizedTest
    @MethodSource("list")
    void getFirstAndLastFromMultiElementsList(MyLinkedList<String> l) {
        l.addFirst("A");
        l.addFirst("B");
        l.addFirst("C");
        assertEquals("C", l.getFirst());
        assertEquals("A", l.getLast());
    }

    @ParameterizedTest
    @MethodSource("list")
    void removeFromSingleAndMultiElementList(MyLinkedList<String> l) {
        l.addLast("A");
        assertFalse(l.isEmpty());
        assertTrue(l.remove("A"));
        assertTrue(l.isEmpty());

        l.addFirst("A");
        l.addFirst("B");
        l.addFirst("C");
        assertEquals("A", l.removeLast());
        assertEquals("C", l.removeFirst());
        assertEquals(1, l.size());
    }
}
