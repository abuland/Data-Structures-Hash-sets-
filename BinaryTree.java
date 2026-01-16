/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package CrossRef;

import com.sun.corba.se.impl.orbutil.graph.NodeData;

/**
 *
 * @author Leicester Ow Buland
 */
public class BinaryTree {

    // Helper class to represent a Node in the tree
    class Node {
        int data;
        Node left, right;

        public Node(int item) {
            data = item;
            left = right = null;
        }
    }

    Node root;

    public BinaryTree() {
        root = null;
    }

    // Fixed findOrInsert method
    public Node findOrInsert(int d) {
        if (root == null) {
            root = new Node(d);
            return root;
        }
        return recursiveInsert(root, d);
    }

    private Node recursiveInsert(Node current, int d) {
        // 1. If the value already exists, return it (the "find" part)
        if (d == current.data) {
            return current;
        }

        // 2. Otherwise, look left or right (the "insert" part)
        if (d < current.data) {
            if (current.left == null) {
                current.left = new Node(d);
                return current.left;
            }
            return recursiveInsert(current.left, d);
        } else {
            if (current.right == null) {
                current.right = new Node(d);
                return current.right;
            }
            return recursiveInsert(current.right, d);
        }
    }
}
