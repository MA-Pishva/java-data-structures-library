package tree;

import java.util.List;

public class BinarySearchTree<E extends Comparable<? super E>> extends BinaryTree<E> {

    public void insert(E value) {
        Node<E> node = new Node<>(value);
        if (root == null) {
            root = node;
            return;
        }
        Node<E> current = root;
        while (true) {
            if (current.getData().compareTo(value) >= 0) {
                if (current.getLeft() == null) {
                    current.setLeft(node);
                    return;
                } else
                    current = current.getLeft();
            } else {
                if (current.getRight() == null) {
                    current.setRight(node);
                    return;
                } else
                    current = current.getRight();
            }
        }
    }

    private Node<E> insertR(Node<E> root, E value) {
        if (root == null)
            root = new Node<>(value);
        else if (root.getData().compareTo(value) >= 0)
            root.setLeft(insertR(root.getLeft(), value));
        else
            root.setRight(insertR(root.getRight(), value));

        return root;
    }

    private void insertR(E value) {
        root = insertR(root, value);
    }

    private boolean contains(Node<E> root, E value) {
        if (root == null)
            return false;
        if (root.getData().equals(value))
            return true;
        if (root.getData().compareTo(value) >= 0)
            return contains(root.getLeft(), value);
        else
            return contains(root.getRight(), value);
    }

    private int levelOfR(Node<E> root, E value, int level) {
        if (root == null)
            return -1;
        else if (root.getData().equals(value))
            return level;
        else if (root.getData().compareTo(value) >= 0)
            return levelOfR(root.getLeft(), value, level + 1);
        else
            return levelOfR(root.getRight(), value, level + 1);
    }

    private E max(Node<E> root) {
        return root.getRight() == null ? root.getData() : max(root.getRight());
    }

    private E min(Node<E> root) {
        return root.getLeft() == null ? root.getData() : min(root.getLeft());
    }

    private Node<E> removeR(Node<E> root, E value) {
        if (root == null)
            return null;
        int cmp = root.getData().compareTo(value);

        if (cmp > 0)
            root.setLeft(removeR(root.getLeft(), value));
        else if (cmp < 0)
            root.setRight(removeR(root.getRight(), value));
        else {
            if (root.getLeft() != null && root.getRight() != null) {
                E min = minR(root.getRight());
                root.setData(min);
                root.setRight(removeR(root.getRight(), min));
            } else
                return root.getLeft() != null ? root.getLeft() : root.getRight();
        }
        return root;
    }

    public void insert(List<E> values) {
        for (E value : values)
            insert(value);
    }

    public void insertR(List<E> values) {
        for (E value : values)
            insertR(value);
    }

    public boolean contains(E value) {
        return contains(root, value);
    }

    public int levelOf(E value) {
        Node<E> current = root;
        int level = 0;

        while (current != null) {
            if (current.getData().equals(value))
                return level;
            if (current.getData().compareTo(value) >= 0)
                current = current.getLeft();
            else
                current = current.getRight();

            level++;
        }
        return -1;
    }

    public int levelOfR(E value) {
        return levelOfR(root, value, 0);
    }

    public E min() {
        if (root == null)
            return null;
        Node<E> current = root;
        while (current.getLeft() != null)
            current = current.getLeft();
        return current.getData();
    }

    public E max() {
        if (root == null)
            return null;
        Node<E> current = root;
        while (current.getRight() != null)
            current = current.getRight();
        return current.getData();
    }

    public E minR(Node<E> root) {
        if (root == null)
            return null;
        return min(root);
    }

    public E maxR(Node<E> root) {
        if (root == null)
            return null;
        return max(root);
    }

    public void removeR(E value) {
        root = removeR(root, value);
    }

    public boolean isAVL() {
        return isAVL(root);
    }

    private boolean isAVL(Node<E> root) {
        if (root == null)
            return true;
        return isAVL(root.getLeft()) &&
                isAVL(root.getRight()) &&
                Math.abs(height(root.getLeft()) - height(root.getRight())) <= 1;
    }
}
