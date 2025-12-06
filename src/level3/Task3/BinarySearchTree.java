package level3.Task3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Level 3 - Task 3: Binary Search Tree (BST) Implementation
 * Supports insert, delete, search, and traversals (in-order, pre-order, post-order).
 */
public class BinarySearchTree {

    static class TreeNode {
        int key;
        TreeNode left, right;
        TreeNode(int key) { this.key = key; }
    }

    private TreeNode root;

    public void insert(int key) {
        root = insertRec(root, key);
    }

    private TreeNode insertRec(TreeNode node, int key) {
        if (node == null) return new TreeNode(key);
        if (key < node.key) node.left = insertRec(node.left, key);
        else if (key > node.key) node.right = insertRec(node.right, key);
        // duplicate keys are ignored
        return node;
    }

    public boolean search(int key) {
        return searchRec(root, key) != null;
    }

    private TreeNode searchRec(TreeNode node, int key) {
        if (node == null || node.key == key) return node;
        if (key < node.key) return searchRec(node.left, key);
        return searchRec(node.right, key);
    }

    public void delete(int key) {
        root = deleteRec(root, key);
    }

    private TreeNode deleteRec(TreeNode node, int key) {
        if (node == null) return null;
        if (key < node.key) node.left = deleteRec(node.left, key);
        else if (key > node.key) node.right = deleteRec(node.right, key);
        else {
            // node with only one child or no child
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            // node with two children: get inorder successor
            TreeNode successor = minValueNode(node.right);
            node.key = successor.key;
            node.right = deleteRec(node.right, successor.key);
        }
        return node;
    }

    private TreeNode minValueNode(TreeNode node) {
        TreeNode current = node;
        while (current.left != null) current = current.left;
        return current;
    }

    public List<Integer> inorder() {
        List<Integer> res = new ArrayList<>();
        inorderRec(root, res);
        return res;
    }

    private void inorderRec(TreeNode node, List<Integer> res) {
        if (node == null) return;
        inorderRec(node.left, res);
        res.add(node.key);
        inorderRec(node.right, res);
    }

    public List<Integer> preorder() {
        List<Integer> res = new ArrayList<>();
        preorderRec(root, res);
        return res;
    }

    private void preorderRec(TreeNode node, List<Integer> res) {
        if (node == null) return;
        res.add(node.key);
        preorderRec(node.left, res);
        preorderRec(node.right, res);
    }

    public List<Integer> postorder() {
        List<Integer> res = new ArrayList<>();
        postorderRec(root, res);
        return res;
    }

    private void postorderRec(TreeNode node, List<Integer> res) {
        if (node == null) return;
        postorderRec(node.left, res);
        postorderRec(node.right, res);
        res.add(node.key);
    }

    // Console demo
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Binary Search Tree Demo");
        while (true) {
            System.out.println("\n1. Insert\n2. Delete\n3. Search\n4. Traversals\n5. Exit");
            System.out.print("Choose an option: ");
            int option;
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter 1-5.");
                continue;
            }

            switch (option) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    try {
                        int val = Integer.parseInt(scanner.nextLine().trim());
                        bst.insert(val);
                        System.out.println("Inserted. In-order: " + bst.inorder());
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid integer.");
                    }
                    break;
                case 2:
                    System.out.print("Enter value to delete: ");
                    try {
                        int val = Integer.parseInt(scanner.nextLine().trim());
                        bst.delete(val);
                        System.out.println("Deleted if present. In-order: " + bst.inorder());
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid integer.");
                    }
                    break;
                case 3:
                    System.out.print("Enter value to search: ");
                    try {
                        int val = Integer.parseInt(scanner.nextLine().trim());
                        System.out.println(bst.search(val) ? "Found" : "Not found");
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid integer.");
                    }
                    break;
                case 4:
                    System.out.println("In-order: " + bst.inorder());
                    System.out.println("Pre-order: " + bst.preorder());
                    System.out.println("Post-order: " + bst.postorder());
                    break;
                case 5:
                    System.out.println("Exiting. Goodbye!");
                    return;
                default:
                    System.out.println("Please choose 1-5.");
            }
        }
    }
}
