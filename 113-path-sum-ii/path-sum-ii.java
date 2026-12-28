/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ll=new ArrayList<>();
        List<Integer> l=new ArrayList<>();
        psum(root,targetSum,ll,l);
        return ll;

    }
    public static void psum(TreeNode root,int targetSum, List<List<Integer>> ll,List<Integer> l){
        if(root==null ) return;
        if(root.left==null && root.right==null && targetSum==root.val){
            l.add(root.val);
            ll.add(new ArrayList<>(l));
            l.remove(l.size()-1);
            return;
        }
        l.add(root.val);
        psum(root.left,targetSum-root.val,ll,l);
        psum(root.right,targetSum-root.val,ll,l);
        l.remove(l.size()-1);
    }
}