package tree;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TreeSuiteTest {

    @Test
    void binaryTreeTraversals() {
        String[] s = new String[]{"A", "B", null, "F", null, null, "C", "D", null, "E", null, null, null};
        BinaryTree<String> b = new BinaryTree<>(Arrays.asList(s));
        assertIterableEquals(Arrays.asList("B", "F", "A", "D", "E", "C"), b.inOrder());
        assertIterableEquals(Arrays.asList("A", "B", "F", "C", "D", "E"), b.preOrder());
        assertIterableEquals(Arrays.asList("F", "B", "E", "D", "C", "A"), b.postOrder());
        assertIterableEquals(Arrays.asList("A", "B", "C", "F", "D", "E"), b.levelOrder());
        assertEquals(6, b.size());
        assertEquals(4, b.height());
        assertEquals(2, b.weight());
        assertEquals(3, b.levelOf("E"));
    }

    @Test
    void bstAndAvlBalancing() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(Arrays.asList(41, 20, 11, 29, 32, 65, 50, 91, 72, 99));
        assertEquals(11, bst.min());
        assertEquals(99, bst.max());
        assertTrue(bst.contains(72));

        AVLTree<Integer> avl = new AVLTree<>();
        avl.add(Arrays.asList(20, 4, 26, 3, 9, 21, 30, 2, 7, 11, 15));
        assertIterableEquals(Arrays.asList(9, 4, 20, 3, 7, 11, 26, 2, 15, 21, 30), avl.levelOrder());
        avl.delete(20);
        assertTrue(avl.isAVL());
    }

    @Test
    void expressionTreeInOrder() {
        ExpressionTree exp = new ExpressionTree("5x-y*6xz+/+");
        assertFalse(exp.inOrder().isEmpty());
    }
}
