package Tree;

class Node{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
    }
}


public class BinaryTree {
Node root;
public void insert(int data){
    root=InsertRec(root,data);
}
public Node InsertRec(Node root, int data) {
   
if(root==null){
    root=new Node(data);
}else if(data<root.data){
    root.left=InsertRec(root.left, data);
}else if(data > root.data){
    root.right=InsertRec(root.right, data);
}
return root;
}


public void inorder(){
 inorderRec(root);
}

public void inorderRec(Node root){
    if(root!=null){
        inorderRec(root.left);
        System.out.println(root.data+"this is the data ");
        inorderRec(root.right);
    }
}
System.out.println;
}
