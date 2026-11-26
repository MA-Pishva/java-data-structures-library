# Java Data Structures & Algorithms Library

A comprehensive collection of generic data structures and classic algorithms implemented from scratch in Java, organized by domain and verified with JUnit 5 parameterized and unit tests.

## Package Overview

### `linkedlist`
- `MyLinkedList<E>`: Unified generic list interface.
- `SinglyLinkedList<E>`: Standard singly linked list with recursive reverse traversal (`what`) and list concatenation.
- `TailedLinkedList<E>`: Singly linked list maintaining a tail pointer for $O(1)$ append and list concatenation.
- `DoublyLinkedList<E>`: Sentinel-headed (`head`/`tail`) doubly linked list supporting bidirectional node insertion and removal.
- `CircularDoublyLinkedList<E>`: Circular sentinel doubly linked list.

### `stack`
- `MyStack<E>` & `Stack<E>`: Generic array-backed LIFO stack with overflow/underflow checks.
- `MultipleStacks<E>`: Dual-stack implementation sharing a single underlying array partition.
- `InfixToPostfix` & `PostfixEval`: Shunting-yard style infix-to-postfix converter (supporting `+`, `-`, `*`, `/`, `^`, and parentheses) and stack-based postfix expression evaluator.

### `queue`
- `MyQueue<T>` & `Queue<T>`: Circular array-backed FIFO queue.
- `Deque<T>`: Double-ended queue supporting $O(1)$ operations at both ends.
- `PriorityQueue<T>` & `PriorityQueueList<T>`: Fixed-priority multi-bucket circular queue and dynamic `HashMap`-backed priority queue.

### `tree`
- `MyBinaryTree<E>` & `BinaryTree<E>`: Generic binary tree supporting pre-order, in-order, post-order, and recursive level-order traversals, height, leaf weight, and node level queries.
- `BinarySearchTree<E>`: Iterative and recursive BST insertion, search, min/max, in-order successor deletion, and AVL balance verification (`isAVL`).
- `AVLTree<E>`: Self-balancing binary search tree implementing automatic single (`leftRotate`, `rightRotate`) and double (`leftRightRotate`, `rightLeftRotate`) rotations on insertion and deletion.
- `ExpressionTree`: Builds an arithmetic expression tree from postfix notation and reconstructs fully parenthesized infix expressions.

### `heap`
- `MyHeap<E>` & `Heap<E>`: Generic array-backed max-heap supporting both $O(n \log n)$ incremental insertion and $O(n)$ bottom-up `heapify` construction with swap-count instrumentation.

### `graph`
- `Graph`: Adjacency-list representation supporting both directed and undirected graphs, iterative and recursive DFS, BFS, DFS spanning tree extraction (`dfsTree`), path reachability (`hasPath`), and connected component discovery (`connectedComponents`).

### `hashtable`
- `HashTable<E>`: Separate-chaining generic hash table backed by `LinkedList` buckets.

### `search`
- `Search<T>`: Generic linear search, iterative binary search, and recursive binary search.
- `MyMatchingString` & `MatchingString`: Substring pattern matching engine supporting case-sensitive and case-insensitive search with prefix-suffix failure shifting.

## Running Tests

```bash
gradle test
```
