package tree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

// 二叉树层序建树 + DFS 前/中/后序遍历
public class BinaryTreeTraversal {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请使用层次遍历方式输入二叉树节点值（使用空格分隔，#表示空节点）：");
        System.out.println("例如：1 2 3 4 5 # # # # # 表示根为1、左2右3、节点2有子节点4和5的二叉树");

        TreeNode root = buildBinaryTree(scanner);

        System.out.println("\n前序遍历（根-左-右）：");
        preorderTraversal(root);
        System.out.println();

        System.out.println("中序遍历（左-根-右）：");
        inorderTraversal(root);
        System.out.println();

        System.out.println("后序遍历（左-右-根）：");
        postorderTraversal(root);
        System.out.println();

        scanner.close();
    }

    // 根据层次遍历输入构建二叉树
    public static TreeNode buildBinaryTree(Scanner scanner) {
        String input = scanner.nextLine();
        String[] values = input.split("\\s+");

        if (values.length == 0 || values[0].equals("#")) {
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(values[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int index = 1;
        while (!queue.isEmpty() && index < values.length) {
            TreeNode current = queue.poll();

            if (index < values.length && !values[index].equals("#")) {
                current.left = new TreeNode(Integer.parseInt(values[index]));
                queue.offer(current.left);
            }
            index++;

            if (index < values.length && !values[index].equals("#")) {
                current.right = new TreeNode(Integer.parseInt(values[index]));
                queue.offer(current.right);
            }
            index++;
        }

        return root;
    }

    // 前序遍历：根 -> 左 -> 右
    public static void preorderTraversal(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }

    // 中序遍历：左 -> 根 -> 右
    public static void inorderTraversal(TreeNode root) {
        if (root == null) return;
        inorderTraversal(root.left);
        System.out.print(root.val + " ");
        inorderTraversal(root.right);
    }

    // 后序遍历：左 -> 右 -> 根
    public static void postorderTraversal(TreeNode root) {
        if (root == null) return;
        postorderTraversal(root.left);
        postorderTraversal(root.right);
        System.out.print(root.val + " ");
    }
}
