package queue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueSuiteTest {

    @Test
    void queueCircularOperations() {
        Queue<Integer> q = new Queue<>(3);
        q.add(1);
        q.add(2);
        q.add(3);
        assertThrows(QueueOverflowException.class, () -> q.add(4));
        assertEquals(1, q.delete());
        q.add(4);
        assertEquals(2, q.front());
        assertEquals(3, q.length());
    }

    @Test
    void dequeOperations() {
        Deque<String> d = new Deque<>(4);
        d.addFirst("A");
        d.addFirst("B");
        d.addLast("C");
        assertEquals("B", d.first());
        assertEquals("C", d.last());
        assertEquals("B", d.deleteFirst());
        assertEquals("C", d.deleteLast());
    }

    @Test
    void priorityQueueImplementations() throws Exception {
        PriorityQueue<String> pq = new PriorityQueue<>(4, 10);
        pq.add("Low", 1);
        pq.add("High", 9);
        assertEquals("High", pq.delete());
        assertEquals("Low", pq.delete());

        PriorityQueueList<String> pql = new PriorityQueueList<>();
        pql.add("A", 30);
        pql.add("F", 90);
        pql.add("B", 40);
        assertEquals("F", pql.delete());
        assertEquals("B", pql.delete());
        assertEquals("A", pql.delete());
    }
}
