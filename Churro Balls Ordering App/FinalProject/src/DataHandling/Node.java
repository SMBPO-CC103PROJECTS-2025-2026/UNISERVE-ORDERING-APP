package DataHandling;
import Users.Account;

public class Node {
    private Account data;
    private Node right;
    private Node left;
    private int height;
    public Node(Account data)
    {
        this.data=data;
        this.right=null;
        this.left=null;
        this.height=1;
    }

    public int getHeight(){return this.height;}
    public void setHeight(int n){this.height=n;}
    public Node getRight(){return this.right;}
    public Node getLeft(){return this.left;}
    public Account getData(){return data;}
    public Node setRight(Node node){return this.right=node;}
    public Node setLeft(Node node){return this.left=node;}
}
