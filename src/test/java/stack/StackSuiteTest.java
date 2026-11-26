package stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackSuiteTest {

    @Test
    void stackOperations() {
        Stack<String> s = new Stack<>(3);
        assertTrue(s.isEmpty());
        s.push("A");
        s.push("B");
        s.push("C");
        assertEquals(3, s.count());
        assertEquals("C", s.peek());
        assertThrows(StackOverflowError.class, () -> s.push("D"));
        assertEquals("C", s.pop());
        assertEquals("B", s.pop());
        assertEquals("A", s.pop());
        assertThrows(StackUnderFlowError.class, s::pop);
    }

    @Test
    void multipleStacksOperations() {
        MultipleStacks<String> ms = new MultipleStacks<>(2, 2);
        ms.pushStack1("A");
        ms.pushStack2("B");
        assertEquals(2, ms.count());
        assertEquals("A", ms.popStack1());
        assertEquals("B", ms.popStack2());
        assertTrue(ms.isEmpty());
    }

    @Test
    void infixAndPostfixEvaluation() {
        assertEquals("ab+", InfixToPostfix.infixToPostfix("a+b"));
        assertEquals("abcde+/*f*+", InfixToPostfix.infixToPostfix("a+b*(c/(d+e))*f"));
        assertEquals(7, PostfixEval.evaluatePostfix("6 2 1 - +"));
        assertEquals(32, PostfixEval.evaluatePostfix("2 5 ^"));
    }
}
