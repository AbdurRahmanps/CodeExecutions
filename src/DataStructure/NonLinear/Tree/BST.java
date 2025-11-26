package DataStructure.NonLinear.Tree;
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BSTTree {

    Node root;

    // Insert a node in BST (recursive)
    Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // Public insert method
    void insert(int value) {
        root = insert(root, value);
    }



    void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }


    void postorder(Node root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }
}

public class BST {
    public static void main(String[] args) {

        BSTTree tree = new BSTTree();


        int[] values = {50, 30, 20, 40, 70, 60, 80};
        for (int v : values) {
            tree.insert(v);
        }

        System.out.println("Inorder Traversal:");
        tree.inorder(tree.root);      // 20 30 40 50 60 70 80

        System.out.println("\nPreorder Traversal:");
        tree.preorder(tree.root);     // 50 30 20 40 70 60 80

        System.out.println("\nPostorder Traversal:");
        tree.postorder(tree.root);    // 20 40 30 60 80 70 50
    }
}


/*


        50
      /    \
    30      70
   /  \    /  \
 20   40  60  80







 */




