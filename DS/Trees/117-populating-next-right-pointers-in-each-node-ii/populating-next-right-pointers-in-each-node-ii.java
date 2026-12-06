/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root==null) return root;

        Node res = root;
        helper(root);

        return res;
    }

    private void helper(Node root){
        Node nextLevelChain = null;
        Node next = null;

        if(root==null) return;

        while(true){
            if(root==null) break;

            if(root.left!=null){
                if(nextLevelChain==null){
                    nextLevelChain = root.left;
                    next = nextLevelChain;
                }else{
                    nextLevelChain.next = root.left;
                    nextLevelChain = nextLevelChain.next;
                }
            }
            if(root.right!=null){
                if(nextLevelChain==null){
                    nextLevelChain = root.right;
                    next = nextLevelChain;
                }else{
                    nextLevelChain.next = root.right;
                    nextLevelChain = nextLevelChain.next;
                }
            }

            root = root.next;
        }

        helper(next);
    }
}