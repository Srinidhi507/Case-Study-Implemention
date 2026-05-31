class Node {
    int key, height;
    Node left, right;

    Node(int d) {
        key = d;
        height = 1;
        left = right = null;
    }
}

public class AVLTree {

    Node root;

    // Get height of node
    int height(Node N) {
        if (N == null)
            return 0;
        return N.height;
    }

    // Get maximum of two numbers
    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Right Rotation
    Node rightRotate(Node y) {

        Node x = y.left;
        Node T2 = x.right;

        // Rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = max(height(y.left),
                height(y.right)) + 1;

        x.height = max(height(x.left),
                height(x.right)) + 1;

        return x;
    }

    // Left Rotation
    Node leftRotate(Node x) {

        Node y = x.right;
        Node T2 = y.left;

        // Rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = max(height(x.left),
                height(x.right)) + 1;

        y.height = max(height(y.left),
                height(y.right)) + 1;

        return y;
    }

    // Get Balance Factor
    int getBalance(Node N) {

        if (N == null)
            return 0;

        return height(N.left)
                - height(N.right);
    }

    // Insert node
    Node insert(Node node, int key) {

        // Normal BST insertion
        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);

        else if (key > node.key)
            node.right = insert(node.right, key);

        else
            return node;

        // Update height
        node.height = 1 + max(height(node.left),
                height(node.right));

        // Get balance factor
        int balance = getBalance(node);

        // LL Case
        if (balance > 1
                && key < node.left.key)
            return rightRotate(node);

        // RR Case
        if (balance < -1
                && key > node.right.key)
            return leftRotate(node);

        // LR Case
        if (balance > 1
                && key > node.left.key) {

            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Case
        if (balance < -1
                && key < node.right.key) {

            node.right =
                    rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Preorder Traversal
    void preOrder(Node node) {

        if (node != null) {

            System.out.print(node.key + " ");

            preOrder(node.left);
            preOrder(node.right);
        }
    }

    // Main Method
    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        int keys[] = {
                105, 115, 125, 135,
                145, 155, 165, 175,
                185, 195, 205, 215
        };

        // Insert values into AVL Tree
        for (int key : keys) {
            tree.root = tree.insert(tree.root, key);
        }

        // Output
        System.out.println("Preorder Traversal of AVL Tree:");
        tree.preOrder(tree.root);
    }
}
