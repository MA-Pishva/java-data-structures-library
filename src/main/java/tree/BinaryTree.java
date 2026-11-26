package tree;

import java.util.*;

public class BinaryTree<E> implements MyBinaryTree<E> {
    protected Node<E> root;

    public BinaryTree() {
        root = null;
    }

    public BinaryTree(E data) {
        root = new Node<>(data);
    }

    public BinaryTree(E data, BinaryTree<E> leftTree, BinaryTree<E> rightTree) {
        root = new Node<>(data);
        if (leftTree != null)
            root.setLeft(leftTree.root);
        if (rightTree != null)
            root.setRight(rightTree.root);
    }

    public BinaryTree(List<E> list) {
        this.root = buildTree(list.listIterator());
    }

    private Node<E> buildTree(ListIterator<E> list) {
        E data = list.next();
        if (data == null)
            return null;

        Node<E> node = new Node<>(data);
        node.setLeft(buildTree(list));
        node.setRight(buildTree(list));
        return node;
    }

    private void inOrder(Node<E> root, List<E> list) {
        if (root == null)
            return;

        inOrder(root.getLeft(), list);
        list.add(root.getData());
        inOrder(root.getRight(), list);
    }

    private void preOrder(Node<E> root, List<E> list) {
        if (root == null)
            return;

        list.add(root.getData());
        preOrder(root.getLeft(), list);
        preOrder(root.getRight(), list);
    }

    private void postOrder(Node<E> root, List<E> list) {
        if (root == null)
            return;
        postOrder(root.getLeft(), list);
        postOrder(root.getRight(), list);
        list.add(root.getData());
    }

    private void levelOrder(List<E> list, Queue<Node<E>> levelNodes) {
        if (levelNodes.isEmpty())
            return;

        int nodeCount = levelNodes.size();
        while (nodeCount > 0) {
            Node<E> node = levelNodes.poll();
            list.add(node.getData());

            if (node.getLeft() != null)
                levelNodes.add(node.getLeft());
            if (node.getRight() != null)
                levelNodes.add(node.getRight());

            nodeCount--;
        }
        levelOrder(list, levelNodes);
    }

    private int size(Node<E> root) {
        if (root == null)
            return 0;
        return 1 + size(root.getLeft()) + size(root.getRight());
    }

    protected int height(Node<E> root) {
        if (root == null)
            return 0;
        return 1 + Math.max(height(root.getLeft()), height(root.getRight()));
    }

    private int weight(Node<E> root) {
        if (root == null)
            return 0;
        if (root.isLeaf())
            return 1;
        return weight(root.getLeft()) + weight(root.getRight());
    }

    private boolean contains(Node<E> root, E data) {
        if (root == null)
            return false;
        if (root.getData().equals(data))
            return true;
        return contains(root.getLeft(), data) || contains(root.getRight(), data);
    }

    private int levelOf(Node<E> root, E data, int level) {
        if (root == null)
            return -1;

        if (root.getData().equals(data))
            return level;

        return Math.max(levelOf(root.getLeft(), data, level + 1), levelOf(root.getRight(), data, level + 1));
    }

    @Override
    public List<E> inOrder() {
        List<E> list = new LinkedList<>();
        inOrder(root, list);
        return list;
    }

    @Override
    public List<E> preOrder() {
        List<E> list = new LinkedList<>();
        preOrder(root, list);
        return list;
    }

    @Override
    public List<E> postOrder() {
        List<E> list = new LinkedList<>();
        postOrder(root, list);
        return list;
    }

    @Override
    public List<E> levelOrder() {
        if (root == null)
            return null;

        List<E> list = new LinkedList<>();
        Queue<Node<E>> levelNodes = new LinkedList<>();
        levelNodes.add(root);
        levelOrder(list, levelNodes);
        return list;
    }

    @Override
    public int size() {
        return size(root);
    }

    @Override
    public int height() {
        return height(root);
    }

    @Override
    public int weight() {
        return weight(root);
    }

    @Override
    public boolean contains(E data) {
        return contains(root, data);
    }

    @Override
    public int levelOf(E data) {
        return levelOf(root, data, 0);
    }

    protected static class Node<E> {
        private E data;
        private Node<E> left;
        private Node<E> right;

        public Node(E data) {
            this.data = data;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getLeft() {
            return left;
        }

        public void setLeft(Node<E> left) {
            this.left = left;
        }

        public Node<E> getRight() {
            return right;
        }

        public void setRight(Node<E> right) {
            this.right = right;
        }

        public boolean isLeaf() {
            return left == null && right == null;
        }
    }
}
