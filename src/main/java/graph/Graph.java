package graph;

import java.util.*;

public class Graph {
    private Map<String, Node> nodes = new HashMap<>();
    private boolean isDirected;
    private int edgeCount;

    public Graph(boolean isDirected) {
        this.isDirected = isDirected;
    }

    public void addNode(String label) {
        Node node = new Node(label);
        nodes.putIfAbsent(label, node);
    }

    public int getNodesCount() {
        return nodes.size();
    }

    public void addEdge(String from, String to) {
        if (from.equals(to))
            throw new IllegalArgumentException("Self-loop is not allowed");

        Node fromNode = nodes.get(from);
        if (fromNode == null)
            throw new IllegalArgumentException("from node not found!");

        Node toNode = nodes.get(to);
        if (toNode == null)
            throw new IllegalArgumentException("to node not found!");

        if (!fromNode.adjList.contains(toNode)) {
            fromNode.adjList.add(toNode);
            edgeCount++;
            if (!isDirected)
                toNode.adjList.add(fromNode);
        }
    }

    public int getEdgeCount() {
        return edgeCount;
    }

    public void removeEdge(String from, String to) {
        Node fromNode = nodes.get(from);
        Node toNode = nodes.get(to);
        if (fromNode != null && toNode != null) {
            if (fromNode.adjList.remove(toNode))
                edgeCount--;
            if (!isDirected)
                toNode.adjList.remove(fromNode);
        }
    }

    public void removeNode(String label) {
        Node node = nodes.get(label);
        if (node == null)
            return;

        for (var n : nodes.keySet())
            if (nodes.get(n).adjList.remove(node))
                edgeCount--;
        if (isDirected)
            edgeCount -= node.adjList.size();
        nodes.remove(label);
    }

    public List<String> dfs(String label) {
        resetNodes();
        Node node = nodes.get(label);

        if (node == null)
            return null;

        Stack<Node> stack = new Stack<>();
        List<String> dfs = new ArrayList<>();
        stack.push(node);

        while (!stack.isEmpty()) {
            Node n = stack.pop();
            if (!n.isVisited()) {
                dfs.add(n.label);
                n.visited = true;
                for (Node adj : n.adjList)
                    if (!adj.isVisited())
                        stack.push(adj);
            }
        }
        return dfs;
    }

    private void resetNodes() {
        for (Node node : nodes.values())
            node.visited = false;
    }

    public List<String> dfsRec(String label) {
        resetNodes();
        Node node = nodes.get(label);
        if (node == null)
            return null;

        List<String> dfsList = new ArrayList<>();
        dfsRec(node, dfsList);

        return dfsList;
    }

    private void dfsRec(Node node, List<String> dfsList) {
        node.visited = true;
        dfsList.add(node.label);

        for (Node n : node.adjList)
            if (!n.isVisited())
                dfsRec(n, dfsList);
    }

    public Graph dfsTree(String label) {
        resetNodes();
        Node node = nodes.get(label);
        if (node == null)
            return null;

        Graph dfsTree = new Graph(isDirected);
        dfsTree(node, node, dfsTree);

        return dfsTree;
    }

    private void dfsTree(Node source, Node dest, Graph dfsTree) {
        dest.visited = true;
        dfsTree.addNode(dest.label);
        dfsTree.addNode(source.label);

        if (!source.label.equals(dest.label))
            dfsTree.addEdge(source.label, dest.label);

        for (var n : dest.adjList)
            if (!n.isVisited())
                dfsTree(dest, n, dfsTree);
    }

    public List<Graph> connectedComponents() {
        if (isDirected)
            throw new RuntimeException("Graph must be undirected");

        resetNodes();
        var cc = new ArrayList<Graph>();

        for (Node node : nodes.values())
            if (!node.isVisited()) {
                var g = new Graph(isDirected);
                dfsTree(node, node, g);
                cc.add(g);
            }
        return cc;
    }

    public int ccCount() {
        if (isDirected)
            throw new RuntimeException("Graph must be undirected");

        resetNodes();
        var cc = 0;

        for (Node node : nodes.values())
            if (!node.isVisited()) {
                cc++;
                dfsRec(node, new ArrayList<>());
            }
        return cc;
    }

    public boolean hasPath(String sourceLabel, String destLabel) {
        return dfs(sourceLabel).contains(destLabel);
    }

    public List<String> bfs(String label) {
        resetNodes();
        Node node = nodes.get(label);

        if (node == null)
            return null;

        Queue<Node> q = new LinkedList<>();
        List<String> bfs = new ArrayList<>();
        q.add(node);

        while (!q.isEmpty()) {
            Node n = q.remove();
            if (!n.isVisited()) {
                bfs.add(n.label);
                n.visited = true;
                for (Node adj : n.adjList)
                    if (!adj.isVisited())
                        q.add(adj);
            }
        }
        return bfs;
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();

        for (var source : nodes.keySet())
            str.append(source).append(": ").append(nodes.get(source).adjList).append("\n");

        return str.toString();
    }

    private static class Node {
        private String label;
        private List<Node> adjList;
        private boolean visited;

        public Node(String label) {
            this.label = label;
            visited = false;
            adjList = new ArrayList<>();
        }

        @Override
        public String toString() {
            return label;
        }

        public boolean isVisited() {
            return visited;
        }
    }
}
