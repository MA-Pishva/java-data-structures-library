package tree;

import java.util.List;

public class AVLTree<E extends Comparable<? super E>> extends BinarySearchTree<E> {

    public AVLTree() {
    }

    public void add(List<E> values) {
        for (E value : values)
            add(value);
    }

    public void add(E value) {
        insert(value);
        Node<E> unBalanced = getUnBalanced(root, value, null);
        balanceTree(value, unBalanced);
    }

    public void delete(E value) {
        removeR(value);
        Node<E> unBalanced = getUnBalancedDelete(root, value, null);
        balanceTreeDelete(value, unBalanced);
    }

    private void balanceTree(E value, Node<E> unBalanced) {
        while (unBalanced != null) {
            balanceRoot(unBalanced, getBalanced(unBalanced));
            unBalanced = getUnBalanced(root, value, null);
        }
    }

    private void balanceTreeDelete(E value, Node<E> unBalanced) {
        while (unBalanced != null) {
            balanceRoot(unBalanced, getBalanced(unBalanced));
            unBalanced = getUnBalancedDelete(root, value, null);
        }
    }

    private Node<E> getBalanced(Node<E> unBalanced) {
        if (balanceDegree(unBalanced) > 1) {
            if (isLeftRightRotate(unBalanced.getLeft()))
                return leftRightRotate(unBalanced);
            else
                return rightRotate(unBalanced);
        } else {
            if (isRightLeftRotate(unBalanced.getRight()))
                return rightLeftRotate(unBalanced);
            else
                return leftRotate(unBalanced);
        }
    }

    private boolean isRightLeftRotate(Node<E> node) {
        return height(node.getLeft()) > height(node.getRight());
    }

    private boolean isLeftRightRotate(Node<E> node) {
        return height(node.getRight()) > height(node.getLeft());
    }

    private void balanceRoot(Node<E> unBalanced, Node<E> balance) {
        if (unBalanced == root)
            root = balance;
        else
            setBalanced(root, balance, unBalanced);
    }

    private void setBalanced(Node<E> root, Node<E> balance, Node<E> unBalanced) {
        if (unBalanced == null)
            return;
        if (root.getData().compareTo(unBalanced.getData()) >= 0) {
            if (root.getLeft() == unBalanced) {
                root.setLeft(balance);
                return;
            }
            setBalanced(root.getLeft(), balance, unBalanced);
        } else {
            if (root.getRight() == unBalanced) {
                root.setRight(balance);
                return;
            }
            setBalanced(root.getRight(), balance, unBalanced);
        }
    }

    private int balanceDegree(Node<E> root) {
        if (root == null)
            return 0;
        return height(root.getLeft()) - height(root.getRight());
    }

    private boolean isBalanced(Node<E> root) {
        int balanceDegree = balanceDegree(root);
        return balanceDegree < 2 && balanceDegree > -2;
    }

    private Node<E> getUnBalanced(Node<E> root, E value, Node<E> unBalanced) {
        if (!isBalanced(root))
            unBalanced = root;
        if (root.getData().equals(value))
            return unBalanced;
        if (root.getData().compareTo(value) >= 0)
            return getUnBalanced(root.getLeft(), value, unBalanced);
        else
            return getUnBalanced(root.getRight(), value, unBalanced);
    }

    private Node<E> getUnBalancedDelete(Node<E> root, E value, Node<E> unBalanced) {
        if (!isBalanced(root))
            unBalanced = root;
        if (root.getData().compareTo(value) >= 0) {
            if (root.getLeft() == null)
                return unBalanced;
            return getUnBalancedDelete(root.getLeft(), value, unBalanced);
        } else {
            if (root.getRight() == null)
                return unBalanced;
            return getUnBalancedDelete(root.getRight(), value, unBalanced);
        }
    }

    private Node<E> rightRotate(Node<E> root) {
        Node<E> c = root.getLeft();
        root.setLeft(root.getLeft().getRight());
        c.setRight(root);
        return c;
    }

    private Node<E> leftRotate(Node<E> root) {
        Node<E> c = root.getRight();
        root.setRight(root.getRight().getLeft());
        c.setLeft(root);
        return c;
    }

    private Node<E> leftRightRotate(Node<E> root) {
        root.setLeft(leftRotate(root.getLeft()));
        return rightRotate(root);
    }

    private Node<E> rightLeftRotate(Node<E> root) {
        root.setRight(rightRotate(root.getRight()));
        return leftRotate(root);
    }
}
