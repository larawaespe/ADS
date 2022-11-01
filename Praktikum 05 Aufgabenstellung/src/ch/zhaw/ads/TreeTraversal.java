package ch.zhaw.ads;

import java.util.LinkedList;
import java.util.Queue;

public class TreeTraversal<T extends Comparable<T>> implements Traversal<T> {
    private final TreeNode<T> root;

    public TreeTraversal(TreeNode<T> root) {
        this.root = root;
    }

    public void inorder(Visitor<T> vis) {

        if(root.left != null){
            new TreeTraversal<>(root.left).inorder(vis);
        }
        vis.visit(root.getValue());
        if(root.right != null){
            new TreeTraversal<>(root.right).inorder(vis);
        }
    }

    public void preorder(Visitor<T> vis) {
        vis.visit(root.getValue());
        if(root.left != null){
            new TreeTraversal<>(root.left).preorder(vis);
        }
        if(root.right != null){
            new TreeTraversal<>(root.right).preorder(vis);
        }
    }

    public void postorder(Visitor<T> vis) {
        if(root.left != null){
            new TreeTraversal<>(root.left).postorder(vis);

        }
        if(root.right != null){
            new TreeTraversal<>(root.right).postorder(vis);
        }
        vis.visit(root.getValue());
    }

    @Override
    public void levelorder(Visitor<T> vistor) {
        TreeNode<T> node = root;
        Queue<TreeNode<T>> q = new LinkedList<>();
        if (node != null) q.add(node);
        while (!q.isEmpty()) {
            node = q.remove();
            vistor.visit(node.getValue());
            if (node.left != null) q.add(node.left);
            if (node.right != null) q.add(node.right);
        }

    }

    @Override
    public void interval(T min, T max, Visitor<T> vistor) {
        if(root.getValue().compareTo(min) >= 0 && root.getValue().compareTo(max) <= 0) {
            vistor.visit(root.getValue());
        }
        if (root.left != null){
            new TreeTraversal<>(root.left).interval(min, max, vistor);
        }
        if (root.right != null){
            new TreeTraversal<>(root.right).interval(min, max, vistor);
        }
    }
}
