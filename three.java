/*Complete the function below
Node is as follows:
class Node{
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}
*/
class GfG {
    boolean isCompleteBT(Node root) {
        // add code here.
        int countNode = noOfnode(root);
        int index=0;
        
        if(IsCBT(root,index,countNode)){
            return true;
        }
        else{
            return false;
        }
        
        
    }
    int noOfNode(Node root){
        if(root==NULL){
            return 0;
        }
        int ans=1+noOfNode(root->left)+noOfNode(root->right);
        return ans;
    }
    boolean IsCBT(Node root,int index,int countNode){
        if(root==NULL){
            return true;
        }
        if(index>=countNode){
            return false;
        }
        else{
            boolean left=IsCBT(root->left,2*index+1,countNode);
            boolean right=IsCBT(root->right,2*index+2,countNode);
            
            return left && right;
        }
    }
    
}








/*
Node defined as
class Node{
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}
*/

class Solution {
    boolean isHeap(Node tree) {
        // code here
        int countNode = noOfNode(root);
        int index = 0;
        
        return IsMaxHeap(root,countNode) && isCBT(root,index,countNode);
        
        
    }
    int noOfNode(Node root) {
        if (root == null) {
            return 0;
        }
        return 1 + noOfNode(root.left) + noOfNode(root.right);
    }

    // Function to check if the binary tree is a Complete Binary Tree
    boolean isCBT(Node root, int index, int countNode) {
        if (root == null) {
            return true;
        }
        if (index >= countNode) {
            return false;
        }

        boolean left = isCBT(root.left, 2 * index + 1, countNode);
        boolean right = isCBT(root.right, 2 * index + 2, countNode);

        return left && right;
    }
    boolean IsMaxHeap(Node root,int countNode){
        if (root == null) {
            return true;
        }
        if (index >= countNode) {
            return false;
        }
        
        /*if(root<root.left || root<root.right){
            return false;
        }
        return true;
        */
        if(root>=root.left && root>=root.right){
            return true;
        }
        boolean left1 = IsMaxHeap(root.left,countNode);
        boolean right1 = IsMaxHeap(root.right,countNode);
}
}