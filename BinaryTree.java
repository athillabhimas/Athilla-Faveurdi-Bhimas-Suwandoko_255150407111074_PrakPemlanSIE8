import java.util.Queue;
import java.util.LinkedList;

public class BinaryTree {
    
    Node root;

    public void add(String data) {
        if (root == null) {
            root = new Node(data);
            return;
        }
        root.add(data);
    }

    public void preTraverse(Node node) {
        if (node == null) return;
        System.out.printf("[" + node.data + "]");
        preTraverse(node.left);
        preTraverse(node.right);
    }

    public void inTraverse(Node node) {
        if (node == null) return;
        inTraverse(node.left);
        System.out.printf("[" + node.data + "]");
        inTraverse(node.right);
    }

    public void postTraverse(Node node) {
        if (node == null) return;
        postTraverse(node.left);
        postTraverse(node.right);
        System.out.printf("[" + node.data + "]");
    }

    public void levelTraverse(Node node) {
        if (node == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node check = queue.poll();

            System.out.print("[" + check.data + "]");

            if (check.left != null) {
                queue.add(check.left);
            }

            if (check.right != null) {
                queue.add(check.right);
            }
        }
    }

    public int count(Node node) {
        if (node == null) {
            return 0;
        } 
        return 1 + count(node.left) + count(node.right);
    }

    public int countLeaf(Node node) {
        if (node == null ) {
            return 0;
        }

        if (node.left == null && node.right == null) {
            return 1;
        }

        return countLeaf(node.left) + countLeaf(node.right);
    }

    public int countHeight(Node node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = countHeight(node.left);
        int rightHeight = countHeight(node.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }
 
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        String[] data = {"I", "A", "F", "C", "B", "E", "G", "D", "J", "H"};

        for (String nilai : data) {
            System.out.println("Nilai " + nilai + " dimasukkan");
            tree.add(nilai);
        }

        System.out.print("PreTraverse: ");
        tree.preTraverse(tree.root);
        System.out.println();

        System.out.print("InTraverse: ");
        tree.inTraverse(tree.root);
        System.out.println();

        System.out.print("PostTraverse: ");
        tree.postTraverse(tree.root);
        System.out.println();

        System.out.print("LevelTraverse: ");
        tree.levelTraverse(tree.root);
        System.out.println();

        System.out.println("Jumlah Node dalam Binary Tree: " + tree.count(tree.root));
        System.out.println("JUmlah Node dalam Binary Tree: " + tree.countLeaf(tree.root));
        System.out.println("Tinggi Binary Tree: " + tree.countHeight(tree.root));
    }

}
