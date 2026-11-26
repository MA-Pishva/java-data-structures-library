package tree;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class ExpressionTree extends BinaryTree<Character> {

    public ExpressionTree(String postfix) {
        Stack<BinaryTree<Character>> stack = new Stack<>();

        for (char c : postfix.toCharArray()) {
            if (Character.isLetterOrDigit(c))
                stack.push(new BinaryTree<>(c));
            else if (c == '*' || c == '+' || c == '/' || c == '-') {
                BinaryTree<Character> right = stack.pop();
                BinaryTree<Character> left = stack.pop();
                stack.push(new BinaryTree<>(c, left, right));
            }
        }
        this.root = stack.pop().root;
    }

    private void inOrder(Node<Character> root, List<Character> list) {
        if (root == null)
            return;

        if (!root.isLeaf())
            list.add('(');

        inOrder(root.getLeft(), list);
        list.add(root.getData());
        inOrder(root.getRight(), list);

        if (!root.isLeaf())
            list.add(')');
    }

    @Override
    public List<Character> inOrder() {
        List<Character> list = new LinkedList<>();
        inOrder(root, list);
        return list;
    }
}
