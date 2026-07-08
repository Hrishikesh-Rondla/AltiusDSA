import java.util.*;

// // Definition for a binary tree node and LCA implementation.
// public class TreeNode {
//     int val;
//     TreeNode left;
//     TreeNode right;
//     TreeNode(int x) { val = x; }
// }
class Solution {
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        TreeNode l = lowestCommonAncestor(root.left, p, q);
        TreeNode r = lowestCommonAncestor(root.right, p, q);
        if (l != null && r != null) return root;
        return l != null ? l:r;
    }
    public static TreeNode buildTree(int[] arr) {
        if (arr.length == 0) return null;
        if (arr[0] == -1) return null;
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(arr[0]);
        q.add(root);
        int i = 1;
        while (i < arr.length) {
            TreeNode node = q.poll();
            if (node == null) break;
            if (i < arr.length) {
                if (arr[i] != -1) {
                    node.left = new TreeNode(arr[i]);
                    q.add(node.left);
                }
                i++;
            }
            if (i < arr.length) {
                if (arr[i] != -1) {
                    node.right = new TreeNode(arr[i]);
                    q.add(node.right);
                }
                i++;
            }
        }
        return root;
    }
    public static TreeNode findNode(TreeNode root, int val) {
        if (root == null) return null;
        if (root.val == val) return root;
        TreeNode left = findNode(root.left, val);
        if (left != null) return left;
        return findNode(root.right, val);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = sc.nextInt();
        int p = sc.nextInt();
        int q = sc.nextInt();
        TreeNode root = buildTree(arr);
        TreeNode p1 = findNode(root, p);
        TreeNode q1 = findNode(root, q);
        TreeNode res = lowestCommonAncestor(root, p1, q1);
        if (res != null) System.out.println(res.val);
        else System.out.println("null");
    }
}