package graph;

import hashtable.HashTable;
import heap.Heap;
import org.junit.jupiter.api.Test;
import search.MatchingString;
import search.Search;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class GraphAndStructuresTest {

    @Test
    void graphTraversalsAndComponents() {
        Graph g = new Graph(false);
        g.addNode("A");
        g.addNode("B");
        g.addNode("C");
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        assertTrue(g.hasPath("A", "C"));
        assertEquals(1, g.ccCount());

        g.addNode("D");
        assertEquals(2, g.ccCount());
    }

    @Test
    void heapAndHashTableAndSearch() {
        Heap<Integer> h = new Heap<>(10);
        h.insert(Arrays.asList(10, 5, 17, 4, 22));
        assertEquals(22, h.remove());
        assertEquals(17, h.remove());

        HashTable<String> ht = new HashTable<>(5);
        ht.put(6, "A");
        ht.put(11, "C");
        assertEquals("A", ht.get(6));
        assertEquals("C", ht.get(11));

        Search<String> search = new Search<>();
        String[] letters = {"a", "b", "c", "d", "e"};
        assertEquals(3, search.binarySearch(letters, "d"));
        assertEquals(3, search.recBinarySearch(letters, "d"));

        MatchingString matcher = new MatchingString(true);
        assertTrue(matcher.booleanMatchString(0, "hello world", "world"));
    }
}
